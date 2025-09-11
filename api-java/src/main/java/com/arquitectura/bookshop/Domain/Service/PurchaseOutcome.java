package com.arquitectura.bookshop.Domain.Service;

import com.arquitectura.bookshop.Domain.Model.InventoryMovement;
import com.arquitectura.bookshop.Domain.Model.OrderItem;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class PurchaseOutcome {
    private List<OrderItem> items;                 // normalizados con unitPrice/lineTotal
    private BigDecimal total;                      // suma de lineTotal
    private List<InventoryMovement> inventoryMovements; // OUT por cada item
}
