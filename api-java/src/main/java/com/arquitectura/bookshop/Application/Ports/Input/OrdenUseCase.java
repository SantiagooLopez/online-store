package com.arquitectura.bookshop.Application.Ports.Input;

import com.arquitectura.bookshop.Domain.Model.Order;
import com.arquitectura.bookshop.Domain.Model.OrderItem;
import java.util.List;

public interface OrdenUseCase {
    Order crearOrden(Long userId, String cardNumber, List<OrderItem> items);
}