package com.connect.validation;

import com.connect.common.Errors;
import com.connect.domain.Contact;
import java.util.regex.Pattern;

/**
 * Validador de formato de email.
 * Aplica SRP: única responsabilidad de validar formato de email.
 */
public class EmailValidator implements DataValidator {
    // Regex simplificada pero robusta para emails (RFC 5322 simplificado)
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
    );

    @Override
    public Errors validate(Contact contact) {
        String email = contact.getEmail();
        
        if (email == null || email.trim().isEmpty()) {
            return Errors.empty(); // Email es opcional si hay teléfono
        }

        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            return Errors.of("El formato del email no es válido: " + email);
        }

        return Errors.empty();
    }
}

