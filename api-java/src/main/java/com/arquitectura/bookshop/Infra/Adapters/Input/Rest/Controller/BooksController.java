package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.Controller;

import com.arquitectura.bookshop.Application.Ports.Input.LibroUseCase;
import com.arquitectura.bookshop.Domain.Model.Book;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request.SearchBooksRequest;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response.BookDetailResponse;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response.BookResponse;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BooksController {

    private final LibroUseCase libros;

    @GetMapping
    public PagedResponse<BookResponse> search(
            @ModelAttribute SearchBooksRequest req
    ) {
        List<Book> data = libros.buscarPorNombre(req.getName(), req.getPage(), req.getSize());
        List<BookResponse> items = data.stream()
                .map(BookResponse::fromDomain).toList();
        return PagedResponse.of(items, req.getPage(), req.getSize(), items.size());
    }

    @GetMapping("/{id}")
    public BookDetailResponse getById(@PathVariable Long id) {
        Book b = libros.buscarPorId(id);
        return BookDetailResponse.fromDomain(b);
    }

    @GetMapping("/isbn/{isbn}")
    public BookDetailResponse getByIsbn(@PathVariable String isbn) {
        Book b = libros.buscarPorIsbn(isbn);
        return BookDetailResponse.fromDomain(b);
    }
}
