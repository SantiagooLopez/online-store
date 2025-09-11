package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository;

import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.MembershipCardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TarjetaJpaRepository extends JpaRepository<MembershipCardEntity, Long> {
    Optional<MembershipCardEntity> findByNumber(String number);
}
