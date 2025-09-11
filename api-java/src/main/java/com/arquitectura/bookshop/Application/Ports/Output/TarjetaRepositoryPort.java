package com.arquitectura.bookshop.Application.Ports.Output;

import com.arquitectura.bookshop.Domain.Model.MemberShipCard;
import java.util.Optional;

public interface TarjetaRepositoryPort {
    Optional<MemberShipCard> findByNumber(String number);
    MemberShipCard save(MemberShipCard card);
    MemberShipCard update(MemberShipCard card);
}