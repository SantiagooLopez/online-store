package com.arquitectura.bookshop.Infra.Adapters.Output.Payments;

import com.arquitectura.bookshop.Application.Ports.Output.PasarelaPagoPort;
import com.arquitectura.bookshop.Application.Ports.Output.TarjetaRepositoryPort;
import com.arquitectura.bookshop.Domain.Exceptions.PaymentRequiredException;
import com.arquitectura.bookshop.Domain.Exceptions.NotFoundException;
import com.arquitectura.bookshop.Domain.Model.MemberShipCard;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class PasarelaPagoFakeAdapter implements PasarelaPagoPort {

    private final TarjetaRepositoryPort tarjetas;

    @Override
    public String autorizar(String cardNumber, BigDecimal amount) {
        MemberShipCard card = tarjetas.findByNumber(cardNumber)
                .orElseThrow(() -> new NotFoundException("card"));
        if (card.getAvailableAmount() == null || card.getAvailableAmount().compareTo(amount) < 0) {
            log.warn("Auth DECLINED - card={} amount={} available={}", cardNumber, amount, card.getAvailableAmount());
            throw new PaymentRequiredException("Insufficient balance");
        }
        String auth = "AUTH-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        log.info("Auth APPROVED - card={} amount={} auth={}", cardNumber, amount, auth);
        return auth;
    }
}
