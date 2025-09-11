package com.arquitectura.bookshop.Application.UseCase;

import com.arquitectura.bookshop.Application.Ports.Input.HistorialUseCase;
import com.arquitectura.bookshop.Application.Ports.Output.OrdenRepositoryPort;
import com.arquitectura.bookshop.Domain.Model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
@RequiredArgsConstructor
public class HistoryService implements HistorialUseCase {

    private final OrdenRepositoryPort ordenes;

    @Override
    public List<Map<String, Object>> listarOrdenesDeUsuario(Long userId, Instant from, Instant to) {
        List<Order> list = ordenes.findByUserAndRange(userId, from, to);
        List<Map<String, Object>> out = new ArrayList<>();
        for (Order o : list) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("orderId", o.getId());
            row.put("userId", o.getUserId());
            row.put("status", o.getStatus());
            row.put("total", o.getTotal());
            row.put("createdAt", o.getCreatedAt());
            out.add(row);
        }
        return out;
    }
}
