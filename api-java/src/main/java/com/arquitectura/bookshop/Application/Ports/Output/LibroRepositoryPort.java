package com.arquitectura.bookshop.Application.Ports.Output;

import com.arquitectura.bookshop.Domain.Model.Book;
import java.util.List;
import java.util.Optional;

public interface LibroRepositoryPort {
    List<Book> findByNameContains(String name, int page, int size);
    Optional<Book> findById(Long id);
    Optional<Book> findByIsbn(String isbn);
    Book save(Book book);
    void deleteById(Long id);
}