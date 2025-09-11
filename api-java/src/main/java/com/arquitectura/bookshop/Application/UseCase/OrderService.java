package com.arquitectura.bookshop.Application.UseCase;

import com.arquitectura.bookshop.Application.Ports.Input.OrdenUseCase;
import com.arquitectura.bookshop.Application.Ports.Output.*;
import com.arquitectura.bookshop.Domain.Exceptions.*;
import com.arquitectura.bookshop.Domain.Model.*;
import com.arquitectura.bookshop.Domain.Service.PurchaseDomainService;
import com.arquitectura.bookshop.Domain.Service.PurchaseOutcome;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService implements OrdenUseCase {

    private final UsuarioRepositoryPort usuarios;
    private final TarjetaRepositoryPort tarjetas;
    private final LibroRepositoryPort libros;
    private final InventarioRepositoryPort inventarios;
    private final OrdenRepositoryPort ordenes;
    private final ItemOrdenRepositoryPort itemsRepo;
    private final MovimientoInventarioRepositoryPort movimientos;
    private final PagoRepositoryPort pagos;
    private final PasarelaPagoPort pasarela;
    private final PurchaseDomainService purchaseService;
    private final CorreoPort correo;

    @Override
    @Transactional
    public Order crearOrden(Long userId, String cardNumber, List<OrderItem> requestedItems) {
        // 1) Cargar usuario y tarjeta
        User user = usuarios.findById(userId).orElseThrow(() -> new NotFoundException("user"));
        MemberShipCard card = tarjetas.findByNumber(cardNumber).orElseThrow(() -> new NotFoundException("card"));
        if (!Objects.equals(card.getUserId(), user.getId())) {
            throw new ForbiddenException("Card does not belong to user");
        }

        // 2) Cargar libros e inventarios requeridos
        Set<Long> bookIds = requestedItems.stream().map(OrderItem::getBookId).collect(Collectors.toSet());
        Map<Long, Book> booksById = new HashMap<>();
        Map<Long, Inventory> invByBookId = new HashMap<>();
        for (Long bid : bookIds) {
            Book b = libros.findById(bid).orElseThrow(() -> new NotFoundException("bookId=" + bid));
            booksById.put(bid, b);
            Inventory inv = inventarios.findByBookId(bid).orElseThrow(() -> new ConflictException("Inventory not found for bookId=" + bid));
            invByBookId.put(bid, inv);
        }

        // 3) Validar negocio y calcular totales/movimientos
        PurchaseOutcome outcome = purchaseService
                .validateAndPricePurchase(user, card, requestedItems, booksById, invByBookId);

        // 4) Autorizar pago (lanza excepción si falla o no hay cupo)
        String authCode = pasarela.autorizar(card.getNumber(), outcome.getTotal());

        // 5) Crear Order y persistir
        Order order = new Order();
        order.setUserId(user.getId());
        order.setStatus("PAID");
        order.setTotal(outcome.getTotal());
        order.setCreatedAt(Instant.now());
        Order saved = ordenes.save(order);

        // 6) Persistir ítems
        List<OrderItem> items = new ArrayList<>();
        for (OrderItem it : outcome.getItems()) {
            OrderItem io = new OrderItem();
            io.setOrderId(saved.getId());
            io.setBookId(it.getBookId());
            io.setQuantity(it.getQuantity());
            io.setUnitPrice(it.getUnitPrice());
            io.setLineTotal(it.getLineTotal());
            items.add(io);
        }
        itemsRepo.saveAll(items);

        // 7) Descontar inventario y registrar movimientos
        for (InventoryMovement mv : outcome.getInventoryMovements()) {
            mv.setOrderId(saved.getId());
            Inventory inv = invByBookId.get(mv.getBookId());
            inv.setStock(inv.getStock() - mv.getQty());
            inventarios.update(inv);
            movimientos.save(mv);
        }

        // 8) Descontar saldo de tarjeta
        card.setAvailableAmount(card.getAvailableAmount().subtract(outcome.getTotal()));
        tarjetas.update(card);

        // 9) Registrar pago
        Payment payment = new Payment();
        payment.setOrderId(saved.getId());
        payment.setAuthCode(authCode);
        payment.setStatus("APPROVED");
        payment.setAmount(outcome.getTotal());
        payment.setCreatedAt(Instant.now());
        pagos.save(payment);

        // 10) Enviar comprobante por correo (HU-15)
        correo.enviarComprobanteCompra(user.getEmail(), saved.getId());

        return saved;
    }
}
