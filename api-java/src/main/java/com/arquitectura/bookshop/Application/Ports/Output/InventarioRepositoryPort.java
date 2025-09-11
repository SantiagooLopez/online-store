package com.arquitectura.bookshop.Application.Ports.Output;

import com.arquitectura.bookshop.Domain.Model.Inventory;
import java.util.Optional;

public interface InventarioRepositoryPort {
    Optional<Inventory> findByBookId(Long bookId);
    Inventory save(Inventory inventory);
    Inventory update(Inventory inventory);
}