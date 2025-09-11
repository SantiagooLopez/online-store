package com.arquitectura.bookshop.Domain.Model;

import lombok.Data;
import java.time.Instant;

@Data
public class InventoryMovement {
  private Long id;
  private Long bookId;
  private Long userId;        // who caused the movement (nullable)
  private Long orderId;       // related order (nullable)
  private String type;        // IN | OUT
  private String reason;      // ORDER | ADJUSTMENT | IMPORT
  private Integer qty;
  private Instant createdAt;
}