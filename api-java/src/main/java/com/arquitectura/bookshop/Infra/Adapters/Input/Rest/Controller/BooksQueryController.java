// Infra.Adapters.Input.Rest.controller.BooksQueryController
package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.Controller;

import com.arquitectura.bookshop.Application.Ports.Input.LibroQueryUseCase;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response.BookResponse;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/books/query")
@RequiredArgsConstructor
public class BooksQueryController {

    private final LibroQueryUseCase query;

    @GetMapping
    public PagedResponse<BookResponse> find(
        @RequestParam(required = false) String name,
        @RequestParam(required = false) String author,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String sort,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size) {

        var data = query.buscar(name, author, category, sort, page, size);
        var items = data.stream().map(BookResponse::fromDomain).toList();
        return PagedResponse.of(items, page, size, items.size());
    }
}
