package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response;

import com.arquitectura.bookshop.Domain.Model.Book;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BookResponse {
    private Long id;
    private String isbn;
    private String title;
    private BigDecimal price;
    private String status;

    public static BookResponse fromDomain(Book b){
        BookResponse r = new BookResponse();
        r.setId(b.getId());
        r.setIsbn(b.getIsbn());
        r.setTitle(b.getTitle());
        r.setPrice(b.getPrice());
        r.setStatus(b.getStatus());
        return r;
    }
}
