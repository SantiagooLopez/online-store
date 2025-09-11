package com.arquitectura.bookshop.Application.UseCase;

import com.arquitectura.bookshop.Application.Ports.Input.LibroUseCase;
import com.arquitectura.bookshop.Application.Ports.Output.LibroRepositoryPort;
import com.arquitectura.bookshop.Domain.Model.Book;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService implements LibroUseCase {

    private final LibroRepositoryPort books;

    @Override
    public List<Book> buscarPorNombre(String name, int page, int size) {
        return books.findByNameContains(name, page, size);
    }

    @Override
    public Book buscarPorId(Long id) {
        return books.findById(id).orElse(null);
    }

    @Override
    public Book buscarPorIsbn(String isbn) {
        return books.findByIsbn(isbn).orElse(null);
    }
}
