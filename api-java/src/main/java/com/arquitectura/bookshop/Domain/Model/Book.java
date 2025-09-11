package com.arquitectura.bookshop.Domain.Model;

import lombok.Data;
import java.math.BigDecimal;
import java.time.Instant;

@Data
public class Book {
  private Long id;
  private String isbn;
  private String title;
  private String author;      // <- NUEVO
  private String description;
  private BigDecimal price;
  private String status;
  private Instant createdAt;
  private Instant updatedAt;
  private String category;
}