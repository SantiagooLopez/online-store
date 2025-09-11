package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response;

import com.arquitectura.bookshop.Domain.Model.User;
import lombok.Data;

import java.time.Instant;

@Data
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String role;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;

    public static UserResponse fromDomain(User u){
        UserResponse r = new UserResponse();
        r.setId(u.getId());
        r.setName(u.getName());
        r.setEmail(u.getEmail());
        r.setRole(u.getRole());
        r.setStatus(u.getStatus());
        r.setCreatedAt(u.getCreatedAt());
        r.setUpdatedAt(u.getUpdatedAt());
        return r;
    }
}
