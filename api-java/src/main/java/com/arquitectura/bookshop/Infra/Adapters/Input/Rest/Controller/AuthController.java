package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.Controller;

import com.arquitectura.bookshop.Application.Ports.Input.UsuarioUseCase;
import com.arquitectura.bookshop.Domain.Model.User;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request.*;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioUseCase usuarios;

    @PostMapping("/register")
    public UserResponse register(@RequestBody RegisterRequest req) {
        User u = usuarios.registrar(req.getName(), req.getEmail(), req.getPassword());
        return UserResponse.fromDomain(u);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest req) {
        return usuarios.login(req.getEmail(), req.getPassword());
    }

    @PostMapping("/password/reset/request")
    public void requestReset(@RequestBody PasswordResetStartRequest req) {
        usuarios.solicitarResetPassword(req.getEmail());
    }

    @PostMapping("/password/reset/confirm")
    public void confirmReset(@RequestBody PasswordResetConfirmRequest req) {
        usuarios.confirmarResetPassword(req.getToken(), req.getNewPassword());
    }
}
