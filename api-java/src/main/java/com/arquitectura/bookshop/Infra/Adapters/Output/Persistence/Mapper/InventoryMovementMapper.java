package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper;

import com.arquitectura.bookshop.Domain.Model.InventoryMovement;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.InventoryMovementEntity;

public class InventoryMovementMapper {

    public static InventoryMovement toDomain(InventoryMovementEntity e) {
        if (e == null) return null;
        InventoryMovement d = new InventoryMovement();
        d.setId(e.getId());
        d.setBookId(e.getBookId());
        d.setUserId(e.getUserId());
        d.setOrderId(e.getOrderId());
        d.setType(e.getType());
        d.setReason(e.getReason());
        d.setQty(e.getQty());
        d.setCreatedAt(e.getCreatedAt());
        return d;
    }

    public static InventoryMovementEntity toEntity(InventoryMovement d) {
        if (d == null) return null;
        InventoryMovementEntity e = new InventoryMovementEntity();
        e.setId(d.getId());
        e.setBookId(d.getBookId());
        e.setUserId(d.getUserId());
        e.setOrderId(d.getOrderId());
        e.setType(d.getType());
        e.setReason(d.getReason());
        e.setQty(d.getQty());
        e.setCreatedAt(d.getCreatedAt());
        return e;
    }
}
