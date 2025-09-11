package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Adapter;

import com.arquitectura.bookshop.Application.Ports.Output.OrdenRepositoryPort;
import com.arquitectura.bookshop.Domain.Model.Order;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper.OrderMapper;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository.OrdenJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class OrdenRepositoryAdapter implements OrdenRepositoryPort {

    private final OrdenJpaRepository repo;

    @Override
    public Order save(Order order) {
        return OrderMapper.toDomain(repo.save(OrderMapper.toEntity(order)));
    }

    @Override
    public Optional<Order> findById(Long id) {
        return repo.findById(id).map(OrderMapper::toDomain);
    }

    @Override
    public List<Order> findByUserAndRange(Long userId, Instant from, Instant to) {
        return repo.findByUserIdAndCreatedAtBetween(userId, from, to)
                .stream().map(OrderMapper::toDomain).collect(Collectors.toList());
    }
}
