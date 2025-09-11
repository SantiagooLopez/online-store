package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "INVENTORY_MOVEMENTS",
       indexes = {
           @Index(name = "ix_mov_book", columnList = "book_id"),
           @Index(name = "ix_mov_user", columnList = "user_id"),
           @Index(name = "ix_mov_order", columnList = "order_id"),
           @Index(name = "ix_mov_created", columnList = "created_at")
       })
@Getter @Setter @NoArgsConstructor
public class InventoryMovementEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movement_id")
    private Long id;

    @Column(name = "book_id", nullable = false)
    private Long bookId;

    @Column(name = "user_id")
    private Long userId;          // nullable

    @Column(name = "order_id")
    private Long orderId;         // nullable

    @Column(nullable = false, length = 10)
    private String type;          // IN | OUT

    @Column(nullable = false, length = 20)
    private String reason;        // ORDER | ADJUSTMENT | IMPORT

    @Column(nullable = false)
    private Integer qty;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
}
