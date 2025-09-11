package com.arquitectura.bookshop.Application.Ports.Output;

import com.arquitectura.bookshop.Domain.Model.InventoryMovement;

public interface MovimientoInventarioRepositoryPort {
    InventoryMovement save(InventoryMovement movement);
}