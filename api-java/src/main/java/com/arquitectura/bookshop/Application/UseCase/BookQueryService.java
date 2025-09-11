// Application.UseCase.BookQueryService
package com.arquitectura.bookshop.Application.UseCase;

import com.arquitectura.bookshop.Application.Ports.Input.LibroQueryUseCase;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository.BookJpaRepository;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper.BookMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.BookEntity;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookQueryService implements LibroQueryUseCase {

    private final BookJpaRepository repo;

    @Override
    public List<com.arquitectura.bookshop.Domain.Model.Book> buscar(
            String name, String author, String category, String sort, int page, int size) {

        Sort s = switch (sort == null ? "" : sort) {
            case "priceAsc"  -> Sort.by(Sort.Direction.ASC, "price");
            case "priceDesc" -> Sort.by(Sort.Direction.DESC, "price");
            case "newest"    -> Sort.by(Sort.Direction.DESC, "createdAt");
            default          -> Sort.unsorted();
        };
        Pageable p = PageRequest.of(page, size, s);
        Page<BookEntity> result;

        if (category != null && !category.isBlank()) {
            result = repo.findByCategoryIgnoreCase(category, p);
        } else if (author != null && !author.isBlank()) {
            result = repo.findByAuthorContainingIgnoreCase(author, p);
        } else if (name != null && !name.isBlank()) {
            result = repo.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(name, name, p);
        } else {
            result = repo.findAll(p);
        }

        return result.map(BookMapper::toDomain).getContent();
    }
}
