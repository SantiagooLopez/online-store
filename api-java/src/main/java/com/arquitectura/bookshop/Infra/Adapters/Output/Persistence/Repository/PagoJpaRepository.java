package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository;

import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PagoJpaRepository extends JpaRepository<PaymentEntity, Long> { }

