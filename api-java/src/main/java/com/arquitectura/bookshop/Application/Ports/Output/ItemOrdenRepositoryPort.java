package com.arquitectura.bookshop.Application.Ports.Output;

import com.arquitectura.bookshop.Domain.Model.OrderItem;
import java.util.List;

public interface ItemOrdenRepositoryPort {
    List<OrderItem> saveAll(List<OrderItem> items);
    List<OrderItem> findByOrderId(Long orderId);
}