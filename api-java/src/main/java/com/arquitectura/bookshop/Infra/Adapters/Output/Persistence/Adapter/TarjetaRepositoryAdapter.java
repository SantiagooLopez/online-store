package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Adapter;

import com.arquitectura.bookshop.Application.Ports.Output.TarjetaRepositoryPort;
import com.arquitectura.bookshop.Domain.Model.MemberShipCard;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper.CardMapper;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository.TarjetaJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TarjetaRepositoryAdapter implements TarjetaRepositoryPort {

    private final TarjetaJpaRepository repo;

    @Override
    public Optional<MemberShipCard> findByNumber(String number) {
        return repo.findByNumber(number).map(CardMapper::toDomain);
    }

    @Override
    public MemberShipCard save(MemberShipCard card) {
        return CardMapper.toDomain(repo.save(CardMapper.toEntity(card)));
    }

    @Override
    public MemberShipCard update(MemberShipCard card) {
        return CardMapper.toDomain(repo.save(CardMapper.toEntity(card)));
    }
}
