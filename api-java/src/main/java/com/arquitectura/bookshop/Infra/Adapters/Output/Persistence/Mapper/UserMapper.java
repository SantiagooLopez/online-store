package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Mapper;

import com.arquitectura.bookshop.Domain.Model.User;
import com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity.UserEntity;

public class UserMapper {
    public static User toDomain(UserEntity e){
        if(e==null) return null;
        User d = new User();
        d.setId(e.getId());
        d.setName(e.getName());
        d.setEmail(e.getEmail());
        d.setPasswordHash(e.getPasswordHash());
        d.setRole(e.getRole());
        d.setStatus(e.getStatus());
        d.setCreatedAt(e.getCreatedAt());
        d.setUpdatedAt(e.getUpdatedAt());
        return d;
    }
    public static UserEntity toEntity(User d){
        if(d==null) return null;
        UserEntity e = new UserEntity();
        e.setId(d.getId());
        e.setName(d.getName());
        e.setEmail(d.getEmail());
        e.setPasswordHash(d.getPasswordHash());
        e.setRole(d.getRole());
        e.setStatus(d.getStatus());
        e.setCreatedAt(d.getCreatedAt());
        e.setUpdatedAt(d.getUpdatedAt());
        return e;
    }
}
