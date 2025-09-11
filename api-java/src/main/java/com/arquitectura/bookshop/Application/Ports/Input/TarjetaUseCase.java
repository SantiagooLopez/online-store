package com.arquitectura.bookshop.Application.Ports.Input;

import com.arquitectura.bookshop.Domain.Model.MemberShipCard;
import java.math.BigDecimal;

public interface TarjetaUseCase {
    MemberShipCard consultarTarjeta(String cardNumber);
    MemberShipCard recargarTarjeta(String cardNumber, Long userId, BigDecimal amount);
}