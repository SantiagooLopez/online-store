package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper;

import com.arquitectura.bookshop.Domain.Model.OrderItem;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.OrderItemEntity;

public class OrderItemMapper {
    public static OrderItem toDomain(OrderItemEntity e){
        if(e==null) return null;
        OrderItem d = new OrderItem();
        d.setId(e.getId());
        d.setOrderId(e.getOrderId());
        d.setBookId(e.getBookId());
        d.setQuantity(e.getQuantity());
        d.setUnitPrice(e.getUnitPrice());
        d.setLineTotal(e.getLineTotal());
        return d;
    }
    public static OrderItemEntity toEntity(OrderItem d){
        if(d==null) return null;
        OrderItemEntity e = new OrderItemEntity();
        e.setId(d.getId());
        e.setOrderId(d.getOrderId());
        e.setBookId(d.getBookId());
        e.setQuantity(d.getQuantity());
        e.setUnitPrice(d.getUnitPrice());
        e.setLineTotal(d.getLineTotal());
        return e;
    }
}
