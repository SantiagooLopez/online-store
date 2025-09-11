package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper;

import com.arquitectura.bookshop.Domain.Model.Order;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.OrderEntity;

public class OrderMapper {
    public static Order toDomain(OrderEntity e){
        if(e==null) return null;
        Order d = new Order();
        d.setId(e.getId());
        d.setUserId(e.getUserId());
        d.setStatus(e.getStatus());
        d.setTotal(e.getTotal());
        d.setCreatedAt(e.getCreatedAt());
        return d;
    }
    public static OrderEntity toEntity(Order d){
        if(d==null) return null;
        OrderEntity e = new OrderEntity();
        e.setId(d.getId());
        e.setUserId(d.getUserId());
        e.setStatus(d.getStatus());
        e.setTotal(d.getTotal());
        e.setCreatedAt(d.getCreatedAt());
        return e;
    }
}
