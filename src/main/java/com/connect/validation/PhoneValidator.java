package com.connect.validation;

import com.connect.common.Errors;
import com.connect.domain.Contact;
import java.util.regex.Pattern;

/**
 * Validador de formato de teléfono.
 * Aplica SRP: única responsabilidad de validar formato de teléfono.
 */
public class PhoneValidator implements DataValidator {
    // Permite dígitos, +, espacios, guiones, paréntesis
    // Longitud entre 7 y 15 dígitos (estándar internacional)
    private static final Pattern PHONE_PATTERN = Pattern.compile(
        "^[+]?[\\d\\s\\-\\(\\)]{7,15}$"
    );

    @Override
    public Errors validate(Contact contact) {
        String telefono = contact.getTelefono();
        
        if (telefono == null || telefono.trim().isEmpty()) {
            return Errors.empty(); // Teléfono es opcional si hay email
        }

        String normalized = telefono.replaceAll("[\\s\\-\\(\\)]", "");
        
        // Verificar que tenga al menos 7 dígitos y máximo 15
        int digitCount = normalized.replaceAll("[^0-9]", "").length();
        if (digitCount < 7 || digitCount > 15) {
            return Errors.of("El teléfono debe tener entre 7 y 15 dígitos: " + telefono);
        }

        if (!PHONE_PATTERN.matcher(telefono.trim()).matches()) {
            return Errors.of("El formato del teléfono no es válido: " + telefono);
        }

        return Errors.empty();
    }
}

