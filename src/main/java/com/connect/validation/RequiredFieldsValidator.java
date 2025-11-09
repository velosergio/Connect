package com.connect.validation;

import com.connect.common.Errors;
import com.connect.domain.Contact;

/**
 * Validador que verifica campos obligatorios.
 * Aplica SRP: única responsabilidad de validar campos requeridos.
 */
public class RequiredFieldsValidator implements DataValidator {
    @Override
    public Errors validate(Contact contact) {
        Errors errors = Errors.empty();

        if (contact.getNombre() == null || contact.getNombre().trim().isEmpty()) {
            errors = errors.add("El nombre es obligatorio");
        }

        boolean hasEmail = contact.getEmail() != null && !contact.getEmail().trim().isEmpty();
        boolean hasTelefono = contact.getTelefono() != null && !contact.getTelefono().trim().isEmpty();

        if (!hasEmail && !hasTelefono) {
            errors = errors.add("Debe proporcionar al menos un email o un teléfono");
        }

        return errors;
    }
}

