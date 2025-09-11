package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request;

import lombok.Data;

@Data
public class PasswordResetStartRequest {
    private String email;
}
