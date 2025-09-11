package com.arquitectura.bookshop.Domain.Model;

import lombok.Data;
import java.time.Instant;

@Data
public class User {
  private Long id;
  private String name;
  private String email;
  private String passwordHash;
  private String role;        // e.g. ADMIN, USER
  private String status;      // e.g. ACTIVE, BLOCKED
  private Instant createdAt;
  private Instant updatedAt;
}