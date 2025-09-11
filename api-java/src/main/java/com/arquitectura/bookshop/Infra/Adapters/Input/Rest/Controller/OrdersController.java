package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.Controller;

import com.arquitectura.bookshop.Application.Ports.Input.OrdenUseCase;
import com.arquitectura.bookshop.Domain.Model.Order;
import com.arquitectura.bookshop.Domain.Model.OrderItem;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request.CreateOrderRequest;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request.OrderItemRequest;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response.OrderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrdersController {

    private final OrdenUseCase ordenes;

    @PostMapping
    public OrderResponse create(@RequestBody CreateOrderRequest req) {
        List<OrderItem> items = req.getItems().stream().map(OrderItemRequest::toDomain).toList();
        Order o = ordenes.crearOrden(req.getUserId(), req.getCardNumber(), items);
        return OrderResponse.fromDomain(o);
    }
}
