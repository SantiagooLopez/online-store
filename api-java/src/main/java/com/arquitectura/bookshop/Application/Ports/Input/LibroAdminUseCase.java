package com.arquitectura.bookshop.Application.Ports.Input;

import com.arquitectura.bookshop.Domain.Model.Book;
import java.math.BigDecimal;

public interface LibroAdminUseCase {
  Book crear(String isbn, String title, String author, String description,
             BigDecimal price, Integer initialStock);

  Book actualizar(Long id, String title, String author, String description,
                  BigDecimal price, String status, Integer stockNullable);

  void eliminar(Long id);
}
