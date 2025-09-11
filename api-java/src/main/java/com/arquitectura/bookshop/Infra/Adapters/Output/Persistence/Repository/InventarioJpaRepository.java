package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository;

import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.InventoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventarioJpaRepository extends JpaRepository<InventoryEntity, Long> {
    // PK = bookId
}
