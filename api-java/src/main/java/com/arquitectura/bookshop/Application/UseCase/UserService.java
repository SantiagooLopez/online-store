package com.arquitectura.bookshop.Application.UseCase;

import com.arquitectura.bookshop.Application.Ports.Input.UsuarioUseCase;
import com.arquitectura.bookshop.Application.Ports.Output.CorreoPort;
import com.arquitectura.bookshop.Application.Ports.Output.UsuarioRepositoryPort;
import com.arquitectura.bookshop.Domain.Exceptions.*;
import com.arquitectura.bookshop.Domain.Model.User;
import com.arquitectura.bookshop.Domain.Service.PasswordPolicy;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.PasswordResetTokenEntity;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository.PasswordResetTokenJpaRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.time.Instant;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UsuarioUseCase {

    private final UsuarioRepositoryPort usuarios;
    private final PasswordPolicy passwordPolicy;
    private final PasswordResetTokenJpaRepository tokens;
    private final CorreoPort correo;

    @Override
    public User registrar(String name, String email, String rawPassword) {
        passwordPolicy.validate(rawPassword);
        Optional<User> existing = usuarios.findByEmail(email);
        if (existing.isPresent()) throw new ConflictException("Email already registered");

        User u = new User();
        u.setName(name);
        u.setEmail(email);
        // TODO: aplicar hash real; por ahora rawPassword como hash para simplificar
        u.setPasswordHash(rawPassword);
        u.setRole("USER");
        u.setStatus("ACTIVE");
        u.setCreatedAt(Instant.now());
        u.setUpdatedAt(Instant.now());
        return usuarios.save(u);
    }

    @Override
    public String login(String email, String rawPassword) {
        User u = usuarios.findByEmail(email).orElseThrow(() -> new UnauthorizedException("Invalid credentials"));
        // TODO: comparar hash; por ahora comparación simple
        if (!rawPassword.equals(u.getPasswordHash())) throw new UnauthorizedException("Invalid credentials");
        // Aquí deberías generar un JWT; devolvemos un token simbólico.
        return "TOKEN-" + u.getId();
    }

    @Override
    public User actualizarParcial(Long id, Map<String, Object> cambios) {
        User u = usuarios.findById(id).orElseThrow(() -> new NotFoundException("user"));
        if (cambios.containsKey("name")) u.setName((String) cambios.get("name"));
        if (cambios.containsKey("email")) u.setEmail((String) cambios.get("email"));
        if (cambios.containsKey("status")) u.setStatus((String) cambios.get("status"));
        u.setUpdatedAt(Instant.now());
        return usuarios.update(u);
    }

    @Override
    public void solicitarResetPassword(String email) {
        User u = usuarios.findByEmail(email).orElseThrow(() -> new NotFoundException("email"));
        PasswordResetTokenEntity t = new PasswordResetTokenEntity();
            t.setUserId(u.getId());
            t.setToken(java.util.UUID.randomUUID().toString());
            t.setExpiresAt(Instant.now().plusSeconds(24 * 3600)); // 24 horas
            t.setUsed(false);
        tokens.save(t);

        // Enlace fake (ajusta dominio del frontend)
        String link = "https://frontend/reset-password?token=" + t.getToken();
        correo.enviarComprobanteCompra(u.getEmail(), u.getId()); // Reutilizamos adapter; si quieres, crea método específico
        // O crea nuevo método en CorreoPort: enviarResetPassword(email, link)
}

    @Override
    public void confirmarResetPassword(String token, String newPassword) {
        var t = tokens.findByToken(token).orElseThrow(() -> new NotFoundException("token"));
        if (t.isUsed() || t.getExpiresAt().isBefore(Instant.now()))
            throw new ValidationException("Token inválido o expirado");

        passwordPolicy.validate(newPassword);
        // buscar usuario y actualizar password
        User u = usuarios.findById(t.getUserId()).orElseThrow(() -> new NotFoundException("user"));
        u.setPasswordHash(newPassword); // TODO: usar encoder real
        usuarios.update(u);

        t.setUsed(true);
        tokens.save(t);
}
    
}
