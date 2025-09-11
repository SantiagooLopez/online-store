package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper;

import com.arquitectura.bookshop.Domain.Model.Book;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.BookEntity;

public class BookMapper {
  public static Book toDomain(BookEntity e){
    if(e==null) return null;
    Book d = new Book();
    d.setId(e.getId());
    d.setIsbn(e.getIsbn());
    d.setTitle(e.getTitle());
    d.setAuthor(e.getAuthor());          // <- NUEVO
    d.setDescription(e.getDescription());
    d.setPrice(e.getPrice());
    d.setStatus(e.getStatus());
    d.setCreatedAt(e.getCreatedAt());
    d.setUpdatedAt(e.getUpdatedAt());
    d.setCategory(e.getCategory()); // toDomain
    return d;
 }
  public static BookEntity toEntity(Book d){
    if(d==null) return null;
    BookEntity e = new BookEntity();
    e.setId(d.getId());
    e.setIsbn(d.getIsbn());
    e.setTitle(d.getTitle());
    e.setAuthor(d.getAuthor());          // <- NUEVO
    e.setDescription(d.getDescription());
    e.setPrice(d.getPrice());
    e.setStatus(d.getStatus());
    e.setCreatedAt(d.getCreatedAt());
    e.setUpdatedAt(d.getUpdatedAt());
    e.setCategory(d.getCategory());
    return e;
  }
}