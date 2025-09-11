package com.arquitectura.bookshop.Application.Ports.Input;

import com.arquitectura.bookshop.Domain.Model.Book;
import java.util.List;

public interface LibroUseCase {
    List<Book> buscarPorNombre(String name, int page, int size);
    Book buscarPorId(Long id);
    Book buscarPorIsbn(String isbn);
}