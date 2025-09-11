package com.arquitectura.bookshop.Application.Ports.Input;

import com.arquitectura.bookshop.Domain.Model.User;
import java.util.Map;

public interface UsuarioUseCase {
    User registrar(String name, String email, String rawPassword);
    String login(String email, String rawPassword);          // devuelve token/JWT u otro identificador
    User actualizarParcial(Long id, Map<String, Object> cambios);
    void solicitarResetPassword(String email);
    void confirmarResetPassword(String token, String newPassword);
}