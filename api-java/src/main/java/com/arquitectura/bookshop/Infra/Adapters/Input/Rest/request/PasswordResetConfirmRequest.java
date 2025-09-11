package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request;

import lombok.Data;

@Data
public class PasswordResetConfirmRequest {
    private String token;
    private String newPassword;
}
