package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository;

import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface BookJpaRepository extends JpaRepository<BookEntity, Long> {
    Optional<BookEntity> findByIsbn(String isbn);
    Page<BookEntity> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    Page<BookEntity> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
            String title, String author, Pageable pageable
    );
    Page<BookEntity> findByAuthorContainingIgnoreCase(String author, Pageable p);
    Page<BookEntity> findByCategoryIgnoreCase(String category, Pageable p);

    
    
}
