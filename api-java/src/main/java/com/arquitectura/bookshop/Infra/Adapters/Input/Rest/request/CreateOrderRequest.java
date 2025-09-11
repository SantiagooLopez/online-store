package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request;

import lombok.Data;
import java.util.List;

@Data
public class CreateOrderRequest {
    private Long userId;
    private String cardNumber;
    private List<OrderItemRequest> items;
}
