package com.arquitectura.bookshop.Domain.Model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Domain model for membership cards (tarjetas de membresía).
 * Representa el estado de negocio, no depende de JPA.
 */
@Data
public class MemberShipCard {
    private Long id;
    private Long userId;                // Usuario dueño de la tarjeta
    private String number;              // Número único de tarjeta
    private String issuer;               // Emisor (ej. "INTERNAL")
    private BigDecimal creditLimit;     // Cupo total asignado
    private BigDecimal availableAmount; // Saldo disponible actual
    private String status;               // ACTIVE / BLOCKED
    private Instant updatedAt;
}
