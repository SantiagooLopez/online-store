package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Adapter;

import com.arquitectura.bookshop.Application.Ports.Output.MovimientoInventarioRepositoryPort;
import com.arquitectura.bookshop.Domain.Model.InventoryMovement;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper.InventoryMovementMapper;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository.MovimientoInventarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MovimientoInventarioRepositoryAdapter implements MovimientoInventarioRepositoryPort {

    private final MovimientoInventarioJpaRepository repo;

    @Override
    public InventoryMovement save(InventoryMovement movement) {
        return InventoryMovementMapper.toDomain(repo.save(InventoryMovementMapper.toEntity(movement)));
    }
}
