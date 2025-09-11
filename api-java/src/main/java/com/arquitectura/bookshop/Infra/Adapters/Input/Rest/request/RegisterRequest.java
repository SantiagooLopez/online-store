package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request;

import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
}
