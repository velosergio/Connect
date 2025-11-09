package com.connect.repository;

import com.connect.domain.Contact;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * Implementación en memoria del repositorio de contactos.
 * Útil para pruebas y desarrollo inicial.
 * Aplica LSP: puede sustituir a ContactRepository sin romper el comportamiento.
 */
public class InMemoryContactRepository implements ContactRepository {
    private final Map<Long, Contact> contacts = new ConcurrentHashMap<>();
    private final Map<String, Long> emailIndex = new ConcurrentHashMap<>();
    private final Map<String, Long> telefonoIndex = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public Long save(Contact contact) {
        Contact existing = contacts.get(contact.getId());
        
        // Actualizar índices si el contacto ya existe
        if (existing != null) {
            if (existing.getEmail() != null) {
                emailIndex.remove(normalizeEmail(existing.getEmail()));
            }
            if (existing.getTelefono() != null) {
                telefonoIndex.remove(normalizeTelefono(existing.getTelefono()));
            }
        }
        
        contacts.put(contact.getId(), contact);
        
        // Actualizar índices
        if (contact.getEmail() != null) {
            emailIndex.put(normalizeEmail(contact.getEmail()), contact.getId());
        }
        if (contact.getTelefono() != null) {
            telefonoIndex.put(normalizeTelefono(contact.getTelefono()), contact.getId());
        }
        
        return contact.getId();
    }

    @Override
    public Long generateNextId() {
        // Si hay contactos, encontrar el máximo ID y usar el siguiente
        if (!contacts.isEmpty()) {
            long maxId = contacts.keySet().stream()
                    .mapToLong(Long::longValue)
                    .max()
                    .orElse(0);
            long nextIdValue = maxId + 1;
            // Asegurar que el contador interno no sea menor
            nextId.updateAndGet(current -> Math.max(current, nextIdValue));
            return nextIdValue;
        }
        return nextId.getAndIncrement();
    }
    
    /**
     * Establece el siguiente ID a usar. Útil cuando se cargan contactos desde archivo.
     */
    public void setNextId(long id) {
        nextId.set(id);
    }

    @Override
    public Optional<Contact> findById(Long id) {
        return Optional.ofNullable(contacts.get(id));
    }

    @Override
    public List<Contact> findByNombre(String nombre) {
        String searchTerm = nombre == null ? "" : nombre.toLowerCase().trim();
        return contacts.values().stream()
                .filter(c -> c.getNombre() != null && 
                            c.getNombre().toLowerCase().contains(searchTerm))
                .sorted(Comparator.comparing(Contact::getNombre))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Contact> findByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return Optional.empty();
        }
        Long id = emailIndex.get(normalizeEmail(email));
        return id != null ? Optional.ofNullable(contacts.get(id)) : Optional.empty();
    }

    @Override
    public Optional<Contact> findByTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            return Optional.empty();
        }
        Long id = telefonoIndex.get(normalizeTelefono(telefono));
        return id != null ? Optional.ofNullable(contacts.get(id)) : Optional.empty();
    }

    @Override
    public List<Contact> findAll() {
        return contacts.values().stream()
                .sorted(Comparator.comparing(Contact::getNombre))
                .collect(Collectors.toList());
    }

    @Override
    public boolean delete(Long id) {
        Contact contact = contacts.remove(id);
        if (contact != null) {
            if (contact.getEmail() != null) {
                emailIndex.remove(normalizeEmail(contact.getEmail()));
            }
            if (contact.getTelefono() != null) {
                telefonoIndex.remove(normalizeTelefono(contact.getTelefono()));
            }
            return true;
        }
        return false;
    }

    @Override
    public int count() {
        return contacts.size();
    }

    private String normalizeEmail(String email) {
        return email == null ? null : email.toLowerCase().trim();
    }

    private String normalizeTelefono(String telefono) {
        if (telefono == null) return null;
        return telefono.replaceAll("[\\s\\-\\(\\)]", "").trim();
    }
}

