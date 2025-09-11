package com.arquitectura.bookshop.Infra.Adapters.Output.Mail;

import com.arquitectura.bookshop.Application.Ports.Output.CorreoPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CorreoAdapter implements CorreoPort {

    @Override
    public void enviarComprobanteCompra(String toEmail, Long orderId) {
        // Fake: solo log. Aquí podrías integrar JavaMailSender o un servicio externo.
        log.info("Comprobante enviado a {} para la orden #{}", toEmail, orderId);
    }
}
