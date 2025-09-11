package com.arquitectura.bookshop.Application.Ports.Output;

public interface CorreoPort {
    void enviarComprobanteCompra(String toEmail, Long orderId);
}