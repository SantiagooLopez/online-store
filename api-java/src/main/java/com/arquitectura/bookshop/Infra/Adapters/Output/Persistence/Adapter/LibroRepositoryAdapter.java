package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Adapter;

import com.arquitectura.bookshop.Application.Ports.Output.LibroRepositoryPort;
import com.arquitectura.bookshop.Domain.Model.Book;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper.BookMapper;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository.BookJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class LibroRepositoryAdapter implements LibroRepositoryPort {

    private final BookJpaRepository repo;

    
    @Override
    public List<Book> findByNameContains(String name, int page, int size) {
    Page<Book> p = repo
        .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
            name, name, PageRequest.of(page, size))
        .map(BookMapper::toDomain);
    return p.getContent();
    }

    @Override
    public Optional<Book> findById(Long id) {
        return repo.findById(id).map(BookMapper::toDomain);
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return repo.findByIsbn(isbn).map(BookMapper::toDomain);
    }

    @Override
    public Book save(Book book) {
        return BookMapper.toDomain(repo.save(BookMapper.toEntity(book)));
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
