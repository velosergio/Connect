package com.connect.validation;

import com.connect.common.Errors;
import com.connect.domain.Contact;
import java.util.ArrayList;
import java.util.List;

/**
 * Validador compuesto que agrupa múltiples validadores.
 * Aplica OCP: permite agregar nuevos validadores sin modificar esta clase.
 * Aplica SRP: única responsabilidad de orquestar validaciones.
 */
public class CompositeValidator implements DataValidator {
    private final List<DataValidator> validators;

    public CompositeValidator(List<DataValidator> validators) {
        this.validators = new ArrayList<>(validators);
    }

    @Override
    public Errors validate(Contact contact) {
        Errors allErrors = Errors.empty();
        
        for (DataValidator validator : validators) {
            Errors errors = validator.validate(contact);
            if (!errors.isEmpty()) {
                allErrors = allErrors.combine(errors);
            }
        }
        
        return allErrors;
    }
}

