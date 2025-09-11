package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response;

import com.arquitectura.bookshop.Domain.Model.Book;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class BookDetailResponse {
    private Long id;
    private String isbn;
    private String title;
    private String description;
    private BigDecimal price;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;

    public static BookDetailResponse fromDomain(Book b){
        BookDetailResponse r = new BookDetailResponse();
        r.setId(b.getId());
        r.setIsbn(b.getIsbn());
        r.setTitle(b.getTitle());
        r.setDescription(b.getDescription());
        r.setPrice(b.getPrice());
        r.setStatus(b.getStatus());
        r.setCreatedAt(b.getCreatedAt());
        r.setUpdatedAt(b.getUpdatedAt());
        return r;
    }
}
