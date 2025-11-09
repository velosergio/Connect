package com.connect.usecase;

import com.connect.common.Errors;
import com.connect.common.Result;
import com.connect.domain.Contact;
import com.connect.repository.ContactRepository;
import com.connect.validation.DataValidator;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Caso de uso principal que orquesta las operaciones CRUD.
 * Aplica SRP: única responsabilidad de coordinar operaciones de negocio.
 * Aplica DIP: depende de abstracciones (ContactRepository, DataValidator, Clock).
 */
public class ContactManager {
    private final ContactRepository repository;
    private final DataValidator validator;
    private final Clock clock;

    public ContactManager(ContactRepository repository, DataValidator validator, Clock clock) {
        this.repository = repository;
        this.validator = validator;
        this.clock = clock;
    }

    public Result<Contact> createContact(String nombre, String telefono, String email,
                                        String direccion, String notas) {
        Instant now = Instant.now(clock);
        
        // Generar nuevo ID incremental
        Long newId = repository.generateNextId();
        Contact contact = Contact.create(newId, nombre, telefono, email, direccion, notas, now);
        
        Errors errors = validator.validate(contact);
        if (!errors.isEmpty()) {
            return Result.failure(errors);
        }

        // Verificar duplicados por email o teléfono
        if (email != null && !email.trim().isEmpty()) {
            Optional<Contact> existing = repository.findByEmail(email);
            if (existing.isPresent()) {
                return Result.failure("Ya existe un contacto con el email: " + email);
            }
        }

        if (telefono != null && !telefono.trim().isEmpty()) {
            Optional<Contact> existing = repository.findByTelefono(telefono);
            if (existing.isPresent()) {
                return Result.failure("Ya existe un contacto con el teléfono: " + telefono);
            }
        }

        repository.save(contact);
        return Result.success(contact);
    }

    public Result<Contact> updateContact(Long id, String nombre, String telefono, String email,
                                        String direccion, String notas) {
        Optional<Contact> existingOpt = repository.findById(id);
        if (existingOpt.isEmpty()) {
            return Result.failure("Contacto no encontrado con ID: " + id);
        }

        Contact existing = existingOpt.get();
        Instant now = Instant.now(clock);
        Contact updated = existing.update(nombre, telefono, email, direccion, notas, now);

        Errors errors = validator.validate(updated);
        if (!errors.isEmpty()) {
            return Result.failure(errors);
        }

        // Verificar duplicados (excluyendo el contacto actual)
        if (email != null && !email.trim().isEmpty()) {
            Optional<Contact> duplicate = repository.findByEmail(email);
            if (duplicate.isPresent() && !duplicate.get().getId().equals(id)) {
                return Result.failure("Ya existe otro contacto con el email: " + email);
            }
        }

        if (telefono != null && !telefono.trim().isEmpty()) {
            Optional<Contact> duplicate = repository.findByTelefono(telefono);
            if (duplicate.isPresent() && !duplicate.get().getId().equals(id)) {
                return Result.failure("Ya existe otro contacto con el teléfono: " + telefono);
            }
        }

        repository.save(updated);
        return Result.success(updated);
    }

    public Result<Contact> deleteContact(Long id) {
        Optional<Contact> contact = repository.findById(id);
        if (contact.isEmpty()) {
            return Result.failure("Contacto no encontrado con ID: " + id);
        }

        boolean deleted = repository.delete(id);
        if (deleted) {
            return Result.success(contact.get());
        }
        return Result.failure("Error al eliminar el contacto");
    }

    public List<Contact> listAllContacts() {
        return repository.findAll();
    }

    public List<Contact> searchContacts(String query) {
        if (query == null || query.trim().isEmpty()) {
            return repository.findAll();
        }

        String searchTerm = query.trim().toLowerCase();
        List<Contact> results = repository.findByNombre(searchTerm);

        // También buscar por email exacto
        repository.findByEmail(searchTerm).ifPresent(results::add);

        // También buscar por teléfono
        repository.findByTelefono(searchTerm).ifPresent(results::add);

        // Eliminar duplicados
        return results.stream()
                .distinct()
                .collect(java.util.stream.Collectors.toList());
    }

    public Optional<Contact> findContactById(Long id) {
        return repository.findById(id);
    }
}

