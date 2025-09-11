package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.Controller;

import com.arquitectura.bookshop.Application.Ports.Input.LibroAdminUseCase;
import com.arquitectura.bookshop.Domain.Exceptions.ForbiddenException;
import com.arquitectura.bookshop.Domain.Model.Book;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request.CreateBookRequest;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request.UpdateBookRequest;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response.BookDetailResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/books")
@RequiredArgsConstructor
public class BooksAdminController {

  private final LibroAdminUseCase admin;

  /** Chequeo simple de admin por header (para pruebas). Reemplázalo por Security/JWT en prod. */
  private void ensureAdmin(String roleHeader){
    if (roleHeader == null || !roleHeader.equalsIgnoreCase("ADMIN")) {
      throw new ForbiddenException("Admin role required");
    }
  }

  @PostMapping
  public BookDetailResponse create(@RequestHeader(name="X-ROLE", required=false) String role,
                                   @Valid @RequestBody CreateBookRequest r) {
    ensureAdmin(role);
    Book b = admin.crear(r.getIsbn(), r.getTitle(), r.getAuthor(),
                         r.getDescription(), r.getPrice(), r.getStock());
    return BookDetailResponse.fromDomain(b);
  }

  @PutMapping("/{id}")
  public BookDetailResponse update(@RequestHeader(name="X-ROLE", required=false) String role,
                                   @PathVariable Long id,
                                   @Valid @RequestBody UpdateBookRequest r) {
    ensureAdmin(role);
    Book b = admin.actualizar(id, r.getTitle(), r.getAuthor(),
                              r.getDescription(), r.getPrice(), r.getStatus(), r.getStock());
    return BookDetailResponse.fromDomain(b);
  }

  @DeleteMapping("/{id}")
  public void delete(@RequestHeader(name="X-ROLE", required=false) String role,
                     @PathVariable Long id) {
    ensureAdmin(role);
    admin.eliminar(id);
  }
}
