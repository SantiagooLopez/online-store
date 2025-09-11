package com.arquitectura.bookshop.Application.Ports.Input;

import com.arquitectura.bookshop.Domain.Model.Book;
import java.util.List;

public interface LibroQueryUseCase {
    List<Book> buscar(String name, String author, String category, String sort, int page, int size);
}