package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response;

import com.arquitectura.bookshop.Domain.Model.MemberShipCard;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class CardResponse {
    private Long id;
    private String number;
    private BigDecimal creditLimit;
    private BigDecimal availableAmount;
    private String status;
    private Instant updatedAt;

    public static CardResponse fromDomain(MemberShipCard c){
        CardResponse r = new CardResponse();
        r.setId(c.getId());
        r.setNumber(c.getNumber());
        r.setCreditLimit(c.getCreditLimit());
        r.setAvailableAmount(c.getAvailableAmount());
        r.setStatus(c.getStatus());
        r.setUpdatedAt(c.getUpdatedAt());
        return r;
    }
}
