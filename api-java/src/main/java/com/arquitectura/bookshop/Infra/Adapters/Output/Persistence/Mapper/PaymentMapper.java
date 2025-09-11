package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper;

import com.arquitectura.bookshop.Domain.Model.Payment;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.PaymentEntity;

public class PaymentMapper {
    public static Payment toDomain(PaymentEntity e){
        if(e==null) return null;
        Payment d = new Payment();
        d.setId(e.getId());
        d.setOrderId(e.getOrderId());
        d.setAuthCode(e.getAuthCode());
        d.setStatus(e.getStatus());
        d.setAmount(e.getAmount());
        d.setCreatedAt(e.getCreatedAt());
        d.setErrorMsg(e.getErrorMsg());
        return d;
    }
    public static PaymentEntity toEntity(Payment d){
        if(d==null) return null;
        PaymentEntity e = new PaymentEntity();
        e.setId(d.getId());
        e.setOrderId(d.getOrderId());
        e.setAuthCode(d.getAuthCode());
        e.setStatus(d.getStatus());
        e.setAmount(d.getAmount());
        e.setCreatedAt(d.getCreatedAt());
        e.setErrorMsg(d.getErrorMsg());
        return e;
    }
}
