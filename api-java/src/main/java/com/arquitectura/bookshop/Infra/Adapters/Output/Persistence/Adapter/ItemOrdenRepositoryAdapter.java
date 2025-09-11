package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Adapter;

import com.arquitectura.bookshop.Application.Ports.Output.ItemOrdenRepositoryPort;
import com.arquitectura.bookshop.Domain.Model.OrderItem;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper.OrderItemMapper;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository.ItemOrdenJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ItemOrdenRepositoryAdapter implements ItemOrdenRepositoryPort {

    private final ItemOrdenJpaRepository repo;

    @Override
    public List<OrderItem> saveAll(List<OrderItem> items) {
        return repo.saveAll(items.stream().map(OrderItemMapper::toEntity).collect(Collectors.toList()))
                .stream().map(OrderItemMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<OrderItem> findByOrderId(Long orderId) {
        return repo.findByOrderId(orderId).stream().map(OrderItemMapper::toDomain).collect(Collectors.toList());
    }
}
