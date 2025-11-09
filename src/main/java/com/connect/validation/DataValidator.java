package com.connect.validation;

import com.connect.common.Errors;
import com.connect.domain.Contact;

/**
 * Interfaz para validadores de datos.
 * Aplica ISP: interfaz pequeña y específica.
 * Aplica OCP: nuevas validaciones se agregan implementando esta interfaz sin modificar código existente.
 */
public interface DataValidator {
    /**
     * Valida un contacto y retorna errores encontrados.
     * Si no hay errores, retorna Errors.empty().
     */
    Errors validate(Contact contact);
}

