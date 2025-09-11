package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Adapter;

import com.arquitectura.bookshop.Application.Ports.Output.PagoRepositoryPort;
import com.arquitectura.bookshop.Domain.Model.Payment;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.PaymentEntity;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper.PaymentMapper;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository.PaymentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PaymentRepositoryAdapter implements PagoRepositoryPort {

  private final PaymentJpaRepository repo;

  @Override
  public Payment save(Payment p) {
    PaymentEntity saved = repo.save(PaymentMapper.toEntity(p));
    return PaymentMapper.toDomain(saved);
  }

  @Override
  public Optional<Payment> findById(Long id) {
    return repo.findById(id).map(PaymentMapper::toDomain);
  }

  @Override
  public List<Payment> findByOrderId(Long orderId) {
    return repo.findByOrderId(orderId).stream()
        .map(PaymentMapper::toDomain).toList();
  }
}
