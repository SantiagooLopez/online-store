package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "BOOKS", indexes = {
        @Index(name = "ix_books_isbn", columnList = "isbn", unique = true),
        @Index(name = "ix_books_title", columnList = "title")
})
@Getter @Setter @NoArgsConstructor
public class BookEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    private Long id;

    @Column(nullable = false, length = 20, unique = true)
    private String isbn;

    @Column(nullable = false, length = 250)
    private String title;

    @Column(nullable = false, length = 150)
    private String author;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String description;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal price;

    @Column(nullable = false, length = 30)
    private String status;      // ACTIVE/INACTIVE

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(length = 80)
    private String category; 
}
