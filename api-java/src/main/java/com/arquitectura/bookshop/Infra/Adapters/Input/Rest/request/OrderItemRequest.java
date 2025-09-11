package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request;

import com.arquitectura.bookshop.Domain.Model.OrderItem;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderItemRequest {
    private Long bookId;
    private Integer quantity;
    private BigDecimal unitPrice; // no se usa a la hora de crear; lo rellena backend
    public OrderItem toDomain(){
        OrderItem d = new OrderItem();
        d.setBookId(bookId);
        d.setQuantity(quantity);
        d.setUnitPrice(unitPrice);
        return d;
    }
}
