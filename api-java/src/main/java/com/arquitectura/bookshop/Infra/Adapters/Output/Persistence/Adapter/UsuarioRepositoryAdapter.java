package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Adapter;

import com.arquitectura.bookshop.Application.Ports.Output.UsuarioRepositoryPort;
import com.arquitectura.bookshop.Domain.Model.User;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.UserEntity;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper.UserMapper;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {

    private final UserJpaRepository repo;

    @Override
    public Optional<User> findById(Long id) {
        return repo.findById(id).map(UserMapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return repo.findByEmail(email).map(UserMapper::toDomain);
    }

    @Override
    public User save(User user) {
        UserEntity saved = repo.save(UserMapper.toEntity(user));
        return UserMapper.toDomain(saved);
    }

    @Override
    public User update(User user) {
        UserEntity saved = repo.save(UserMapper.toEntity(user));
        return UserMapper.toDomain(saved);
    }
}
