package com.arquitectura.bookshop.Domain.Service;

import com.arquitectura.bookshop.Domain.Exceptions.ValidationException;

import org.springframework.stereotype.Service;
@Service

public class PasswordPolicy {

    /**
     * Debe tener: 8+ caracteres, 1 mayúscula, 1 número.
     */
    public void validate(String rawPassword) {
        if (rawPassword == null || rawPassword.length() < 8)
            throw new ValidationException("Password must be at least 8 characters");
        if (!rawPassword.matches(".*[A-Z].*"))
            throw new ValidationException("Password must contain at least one uppercase letter");
        if (!rawPassword.matches(".*\\d.*"))
            throw new ValidationException("Password must contain at least one number");
    }
}
