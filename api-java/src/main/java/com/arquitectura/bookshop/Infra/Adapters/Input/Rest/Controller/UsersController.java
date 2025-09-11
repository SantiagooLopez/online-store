package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.Controller;

import com.arquitectura.bookshop.Application.Ports.Input.UsuarioUseCase;
import com.arquitectura.bookshop.Domain.Model.User;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request.PatchUserRequest;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UsersController {

    private final UsuarioUseCase usuarios;

    @PatchMapping("/{id}")
    public UserResponse patch(@PathVariable Long id, @RequestBody PatchUserRequest req) {
        User u = usuarios.actualizarParcial(id, req.toMap());
        return UserResponse.fromDomain(u);
    }
}
