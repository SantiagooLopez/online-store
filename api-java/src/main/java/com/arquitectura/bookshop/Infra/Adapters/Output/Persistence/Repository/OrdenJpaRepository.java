package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository;

import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface OrdenJpaRepository extends JpaRepository<OrderEntity, Long> {
    List<OrderEntity> findByUserIdAndCreatedAtBetween(Long userId, Instant from, Instant to);
}
