package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper;

import com.arquitectura.bookshop.Domain.Model.MemberShipCard;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.MembershipCardEntity;

public class CardMapper {
    public static MemberShipCard toDomain(MembershipCardEntity e){
        if (e == null) return null;
        MemberShipCard d = new MemberShipCard();
        d.setId(e.getId());
        d.setUserId(e.getUserId());
        d.setNumber(e.getNumber());
        d.setIssuer(e.getIssuer());
        d.setCreditLimit(e.getCreditLimit());        // <- compila si el import es el correcto
        d.setAvailableAmount(e.getAvailableAmount());
        d.setStatus(e.getStatus());
        d.setUpdatedAt(e.getUpdatedAt());
        return d;
    }
    public static MembershipCardEntity toEntity(MemberShipCard d){
        if (d == null) return null;
        MembershipCardEntity e = new MembershipCardEntity();
        e.setId(d.getId());
        e.setUserId(d.getUserId());
        e.setNumber(d.getNumber());
        e.setIssuer(d.getIssuer());
        e.setCreditLimit(d.getCreditLimit());
        e.setAvailableAmount(d.getAvailableAmount());
        e.setStatus(d.getStatus());
        e.setUpdatedAt(d.getUpdatedAt());
        return e;
    }
}
