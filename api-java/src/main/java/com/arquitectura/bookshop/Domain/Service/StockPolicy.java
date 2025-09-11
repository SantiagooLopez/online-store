package com.arquitectura.bookshop.Domain.Service;

import com.arquitectura.bookshop.Domain.Exceptions.ConflictException;
import com.arquitectura.bookshop.Domain.Model.Inventory;
import org.springframework.stereotype.Service;

@Service
public class StockPolicy {

    /**
     * Verifica que el inventario tenga stock suficiente.
     * @return stock remanente hipotético (no persiste)
     */
    public int ensureSufficientStock(Inventory inv, int requestedQty) {
        if (inv == null || inv.getStock() == null)
            throw new ConflictException("Inventory not found");
        int remaining = inv.getStock() - requestedQty;
        if (remaining < 0) throw new ConflictException("Insufficient stock");
        return remaining;
    }
}
