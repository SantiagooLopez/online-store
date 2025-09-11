package com.arquitectura.bookshop.Domain.Model;

import lombok.Data;
import java.math.BigDecimal;
import java.time.Instant;

@Data
public class Order {
  private Long id;
  private Long userId;
  private String status;      // e.g. PAID, FAILED, PENDING
  private BigDecimal total;
  private Instant createdAt;
}