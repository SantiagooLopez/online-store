package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response;

import com.arquitectura.bookshop.Domain.Model.Order;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class OrderResponse {
    private Long id;
    private Long userId;
    private String status;
    private BigDecimal total;
    private Instant createdAt;

    public static OrderResponse fromDomain(Order o){
        OrderResponse r = new OrderResponse();
        r.setId(o.getId());
        r.setUserId(o.getUserId());
        r.setStatus(o.getStatus());
        r.setTotal(o.getTotal());
        r.setCreatedAt(o.getCreatedAt());
        return r;
    }
}
