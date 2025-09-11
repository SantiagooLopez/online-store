package com.arquitectura.bookshop.Application.UseCase;

import com.arquitectura.bookshop.Application.Ports.Input.TarjetaUseCase;
import com.arquitectura.bookshop.Application.Ports.Output.TarjetaRepositoryPort;
import com.arquitectura.bookshop.Application.Ports.Output.UsuarioRepositoryPort;
import com.arquitectura.bookshop.Domain.Exceptions.NotFoundException;
import com.arquitectura.bookshop.Domain.Model.MemberShipCard;
import com.arquitectura.bookshop.Domain.Model.User;
import com.arquitectura.bookshop.Domain.Service.TopUpDomainService;
import com.arquitectura.bookshop.Domain.Service.TopUpOutcome;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CardService implements TarjetaUseCase {

    private final UsuarioRepositoryPort usuarios;
    private final TarjetaRepositoryPort tarjetas;
    private final TopUpDomainService topUpService;

    @Override
    public MemberShipCard consultarTarjeta(String cardNumber) {
        return tarjetas.findByNumber(cardNumber).orElse(null);
    }

    @Override
    @Transactional
    public MemberShipCard recargarTarjeta(String cardNumber, Long userId, BigDecimal amount) {
        User user = usuarios.findById(userId).orElseThrow(() -> new NotFoundException("user"));
        MemberShipCard card = tarjetas.findByNumber(cardNumber).orElseThrow(() -> new NotFoundException("card"));
        TopUpOutcome out = topUpService.validateAndPreviewTopUp(user, card, amount);
        card.setAvailableAmount(out.getNewBalance());
        return tarjetas.update(card);
    }
}
