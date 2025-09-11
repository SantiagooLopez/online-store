package com.arquitectura.bookshop.Domain.Service;

import com.arquitectura.bookshop.Domain.Exceptions.ConflictException;
import com.arquitectura.bookshop.Domain.Exceptions.ForbiddenException;
import com.arquitectura.bookshop.Domain.Exceptions.NotFoundException;
import com.arquitectura.bookshop.Domain.Exceptions.PaymentRequiredException;
import com.arquitectura.bookshop.Domain.Exceptions.ValidationException;
import com.arquitectura.bookshop.Domain.Model.Book;
import com.arquitectura.bookshop.Domain.Model.Inventory;
import com.arquitectura.bookshop.Domain.Model.InventoryMovement;
import com.arquitectura.bookshop.Domain.Model.MemberShipCard;
import com.arquitectura.bookshop.Domain.Model.OrderItem;
import com.arquitectura.bookshop.Domain.Model.User;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class PurchaseDomainService {

    /**
     * Valida negocio y calcula precios/afectaciones de inventario antes de crear la orden.
     */
    public PurchaseOutcome validateAndPricePurchase(
            User user,
            MemberShipCard card,
            List<OrderItem> requestedItems,
            Map<Long, Book> booksById,
            Map<Long, Inventory> inventoryByBookId
    ) {
        if (user == null || user.getId() == null) throw new NotFoundException("user");
        if (card == null) throw new NotFoundException("membershipCard");
        if (!Objects.equals(card.getUserId(), user.getId())) throw new ForbiddenException("Card does not belong to user");
        if (!"ACTIVE".equalsIgnoreCase(card.getStatus())) throw new ValidationException("Card is not ACTIVE");
        if (requestedItems == null || requestedItems.isEmpty()) throw new ValidationException("Order must contain at least one item");

        List<OrderItem> normalized = new ArrayList<>();
        List<InventoryMovement> movements = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem req : requestedItems) {
            if (req == null || req.getBookId() == null) throw new ValidationException("Item without bookId");
            if (req.getQuantity() == null || req.getQuantity() < 1) throw new ValidationException("Quantity must be >= 1");

            Book book = booksById.get(req.getBookId());
            if (book == null) throw new NotFoundException("bookId=" + req.getBookId());
            if (!"ACTIVE".equalsIgnoreCase(book.getStatus())) throw new ValidationException("Book is not available");

            Inventory inv = inventoryByBookId.get(req.getBookId());
            if (inv == null) throw new ConflictException("Inventory not found for bookId=" + req.getBookId());
            if (inv.getStock() == null || inv.getStock() < req.getQuantity())
                throw new ConflictException("Insufficient stock for bookId=" + req.getBookId());

            // Normaliza precios desde catálogo
            OrderItem item = new OrderItem();
            item.setBookId(req.getBookId());
            item.setQuantity(req.getQuantity());
            item.setUnitPrice(book.getPrice());
            item.setLineTotal(book.getPrice().multiply(BigDecimal.valueOf(req.getQuantity())));
            normalized.add(item);

            total = total.add(item.getLineTotal());

            // Movimiento de inventario OUT (se aplicará al confirmar)
            InventoryMovement mv = new InventoryMovement();
            mv.setBookId(req.getBookId());
            mv.setOrderId(null);        // se setea al crear la orden
            mv.setUserId(user.getId());
            mv.setType("OUT");
            mv.setReason("ORDER");
            mv.setQty(req.getQuantity());
            movements.add(mv);
        }

        // Validación de cupo disponible de la tarjeta
        if (card.getAvailableAmount() == null || card.getAvailableAmount().compareTo(total) < 0) {
            throw new PaymentRequiredException("Insufficient balance on card");
        }

        PurchaseOutcome out = new PurchaseOutcome();
        out.setItems(normalized);
        out.setTotal(total);
        out.setInventoryMovements(movements);
        return out;
    }
}
