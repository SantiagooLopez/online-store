package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Adapter;

import com.arquitectura.bookshop.Application.Ports.Output.InventarioRepositoryPort;
import com.arquitectura.bookshop.Domain.Model.Inventory;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper.InventoryMapper;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository.InventarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class InventarioRepositoryAdapter implements InventarioRepositoryPort {

    private final InventarioJpaRepository repo;

    @Override
    public Optional<Inventory> findByBookId(Long bookId) {
        return repo.findById(bookId).map(InventoryMapper::toDomain);
    }

    @Override
    public Inventory save(Inventory inventory) {
        return InventoryMapper.toDomain(repo.save(InventoryMapper.toEntity(inventory)));
    }

    @Override
    public Inventory update(Inventory inventory) {
        return InventoryMapper.toDomain(repo.save(InventoryMapper.toEntity(inventory)));
    }
}
