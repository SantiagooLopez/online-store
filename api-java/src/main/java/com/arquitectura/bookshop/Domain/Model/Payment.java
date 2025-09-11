package com.arquitectura.bookshop.Domain.Model;

import lombok.Data;
import java.math.BigDecimal;
import java.time.Instant;

@Data
public class Payment {
  private Long id;
  private Long orderId;
  private String authCode;    // authorization code (nullable if failed)
  private String status;      // APPROVED | DECLINED | ERROR
  private BigDecimal amount;
  private Instant createdAt;
  private String errorMsg;    // failure detail if any
}