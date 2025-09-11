package com.arquitectura.bookshop.Application.Ports.Output;

import com.arquitectura.bookshop.Domain.Model.Order;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface OrdenRepositoryPort {
    Order save(Order order);
    Optional<Order> findById(Long id);
    List<Order> findByUserAndRange(Long userId, Instant from, Instant to);
}