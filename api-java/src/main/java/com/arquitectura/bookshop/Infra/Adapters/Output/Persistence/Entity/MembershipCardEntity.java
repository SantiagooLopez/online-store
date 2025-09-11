package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "MEMBERSHIP_CARDS", indexes = {
        @Index(name = "ix_cards_number", columnList = "number", unique = true),
        @Index(name = "ix_cards_user", columnList = "user_id")
})
@Getter @Setter @NoArgsConstructor
public class MembershipCardEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "card_id")
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(nullable = false, length = 40, unique = true)
    private String number;

    @Column(length = 60)
    private String issuer;

    @Column(name = "credit_limit", precision = 19, scale = 2)
    private BigDecimal creditLimit;

    @Column(name = "available_amount", precision = 19, scale = 2)
    private BigDecimal availableAmount;

    @Column(nullable = false, length = 30)
    private String status; // ACTIVE/BLOCKED

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
