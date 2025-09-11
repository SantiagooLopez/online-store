package com.arquitectura.bookshop.Domain.Model;


import lombok.Data;
import java.time.Instant;

@Data
public class Inventory {
  private Long bookId;        // PK/FK to book
  private Integer stock;
  private Instant updatedAt;
}