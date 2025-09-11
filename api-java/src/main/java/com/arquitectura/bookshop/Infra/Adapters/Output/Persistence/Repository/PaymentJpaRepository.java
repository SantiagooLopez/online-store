package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository;

import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentJpaRepository extends JpaRepository<PaymentEntity, Long> {
    List<PaymentEntity> findByOrderId(Long orderId);
}