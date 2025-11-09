package com.connect.repository;

import com.connect.domain.Contact;
import java.util.List;
import java.util.Optional;

/**
 * Interfaz del repositorio de contactos.
 * Aplica ISP: interfaz pequeña y específica.
 * Aplica DIP: los clientes dependen de esta abstracción, no de implementaciones concretas.
 */
public interface ContactRepository {
    /**
     * Guarda un contacto. Si ya existe (mismo ID), lo actualiza.
     * Retorna el ID asignado al contacto (nuevo o existente).
     */
    Long save(Contact contact);

    /**
     * Genera un nuevo ID incremental.
     */
    Long generateNextId();

    /**
     * Busca un contacto por su ID.
     */
    Optional<Contact> findById(Long id);

    /**
     * Busca contactos por nombre (búsqueda parcial, case-insensitive).
     */
    List<Contact> findByNombre(String nombre);

    /**
     * Busca un contacto por email exacto.
     */
    Optional<Contact> findByEmail(String email);

    /**
     * Busca un contacto por teléfono (normalizado).
     */
    Optional<Contact> findByTelefono(String telefono);

    /**
     * Obtiene todos los contactos.
     */
    List<Contact> findAll();

    /**
     * Elimina un contacto por su ID.
     */
    boolean delete(Long id);

    /**
     * Cuenta el total de contactos.
     */
    int count();
}

