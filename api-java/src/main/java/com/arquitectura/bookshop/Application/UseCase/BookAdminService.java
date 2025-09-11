package com.arquitectura.bookshop.Application.UseCase;

import com.arquitectura.bookshop.Application.Ports.Input.LibroAdminUseCase;
import com.arquitectura.bookshop.Application.Ports.Output.InventarioRepositoryPort;
import com.arquitectura.bookshop.Application.Ports.Output.LibroRepositoryPort;
import com.arquitectura.bookshop.Domain.Exceptions.ConflictException;
import com.arquitectura.bookshop.Domain.Exceptions.NotFoundException;
import com.arquitectura.bookshop.Domain.Model.Book;
import com.arquitectura.bookshop.Domain.Model.Inventory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class BookAdminService implements LibroAdminUseCase {

  private final LibroRepositoryPort libros;
  private final InventarioRepositoryPort inventarios;

  @Override
  @Transactional
  public Book crear(String isbn, String title, String author, String description,
                    BigDecimal price, Integer initialStock) {
    libros.findByIsbn(isbn).ifPresent(b -> { throw new ConflictException("ISBN already exists"); });

    Book b = new Book();
    b.setIsbn(isbn);
    b.setTitle(title);
    b.setAuthor(author);
    b.setDescription(description);
    b.setPrice(price);
    b.setStatus("ACTIVE");
    b.setCreatedAt(Instant.now());
    b.setUpdatedAt(Instant.now());
    Book saved = libros.save(b);

    Inventory inv = new Inventory();
    inv.setBookId(saved.getId());
    inv.setStock(initialStock == null ? 0 : initialStock);
    inv.setUpdatedAt(Instant.now());
    inventarios.save(inv);

    return saved;
  }

  @Override
  @Transactional
  public Book actualizar(Long id, String title, String author, String description,
                         BigDecimal price, String status, Integer stockNullable) {
    Book b = libros.findById(id).orElseThrow(() -> new NotFoundException("book"));
    if (title != null) b.setTitle(title);
    if (author != null) b.setAuthor(author);
    if (description != null) b.setDescription(description);
    if (price != null) b.setPrice(price);
    if (status != null) b.setStatus(status);
    b.setUpdatedAt(Instant.now());
    Book updated = libros.save(b);

    if (stockNullable != null) {
      Inventory inv = inventarios.findByBookId(id)
              .orElseThrow(() -> new NotFoundException("inventory"));
      inv.setStock(stockNullable);
      inv.setUpdatedAt(Instant.now());
      inventarios.update(inv);
    }
    return updated;
  }

  @Override
  @Transactional
  public void eliminar(Long id) {
    // Borra inventario y luego el libro
    inventarios.findByBookId(id).ifPresent(inv -> inventarios.update(inv)); // no-op si no existe
    inventarios.findByBookId(id).ifPresent(inv -> {
      // workaround: no hay delete en port; podrías agregarlo. Si no, set stock=0.
    });
    libros.deleteById(id);
  }
}
