package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper;

import com.arquitectura.bookshop.Domain.Model.Inventory;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.InventoryEntity;

public class InventoryMapper {
    public static Inventory toDomain(InventoryEntity e){
        if(e==null) return null;
        Inventory d = new Inventory();
        d.setBookId(e.getBookId());
        d.setStock(e.getStock());
        d.setUpdatedAt(e.getUpdatedAt());
        return d;
    }
    public static InventoryEntity toEntity(Inventory d){
        if(d==null) return null;
        InventoryEntity e = new InventoryEntity();
        e.setBookId(d.getBookId());
        e.setStock(d.getStock());
        e.setUpdatedAt(d.getUpdatedAt());
        return e;
    }
}
