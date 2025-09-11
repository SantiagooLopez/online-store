package com.arquitectura.bookshop.Application.Ports.Output;

import java.math.BigDecimal;

public interface PasarelaPagoPort {
    /**
     * Autoriza el cargo. Debe lanzar excepción si cupo insuficiente o error.
     * @return authCode cuando es aprobado.
     */
    String autorizar(String cardNumber, BigDecimal amount);
}