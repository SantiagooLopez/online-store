package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "INVENTORY")
@Getter @Setter @NoArgsConstructor
public class InventoryEntity {
    @Id
    @Column(name = "book_id")
    private Long bookId;          // PK = FK a BOOKS

    @Column(nullable = false)
    private Integer stock;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
