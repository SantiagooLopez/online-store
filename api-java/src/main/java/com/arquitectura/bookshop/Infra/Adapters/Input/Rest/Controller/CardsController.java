package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.Controller;

import com.arquitectura.bookshop.Application.Ports.Input.TarjetaUseCase;
import com.arquitectura.bookshop.Domain.Model.MemberShipCard;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request.TopUpRequest;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response.CardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
public class CardsController {

    private final TarjetaUseCase tarjetas;

    @GetMapping("/{number}")
    public CardResponse get(@PathVariable String number) {
        MemberShipCard c = tarjetas.consultarTarjeta(number);
        return CardResponse.fromDomain(c);
    }

    @PostMapping("/{number}/topup")
    public CardResponse topup(@PathVariable String number, @RequestBody TopUpRequest req) {
        MemberShipCard c = tarjetas.recargarTarjeta(number, req.getUserId(), req.getAmount());
        return CardResponse.fromDomain(c);
    }
}
