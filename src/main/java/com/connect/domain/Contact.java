package com.connect.domain;

import java.time.Instant;
import java.util.Objects;

/**
 * Entidad que representa un contacto.
 * Aplica SRP: única responsabilidad de representar datos de un contacto.
 * Inmutable: los campos críticos (id, createdAt) no pueden modificarse después de la creación.
 */
public class Contact {
    private final Long id;
    private final String nombre;
    private final String telefono;
    private final String email;
    private final String direccion;
    private final String notas;
    private final Instant createdAt;
    private final Instant updatedAt;

    private Contact(Long id, String nombre, String telefono, String email, 
                   String direccion, String notas, Instant createdAt, Instant updatedAt) {
        this.id = Objects.requireNonNull(id, "ID no puede ser nulo");
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.notas = notas;
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt no puede ser nulo");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt no puede ser nulo");
    }

    public static Contact create(Long id, String nombre, String telefono, String email, 
                                String direccion, String notas, Instant now) {
        return new Contact(id, nombre, telefono, email, direccion, notas, now, now);
    }

    public static Contact create(Long id, String nombre, String telefono, String email,
                                String direccion, String notas, Instant createdAt, Instant updatedAt) {
        return new Contact(id, nombre, telefono, email, direccion, notas, createdAt, updatedAt);
    }

    public Contact update(String nombre, String telefono, String email,
                         String direccion, String notas, Instant now) {
        return new Contact(
            this.id,  // ID inmutable
            nombre != null ? nombre : this.nombre,
            telefono != null ? telefono : this.telefono,
            email != null ? email : this.email,
            direccion != null ? direccion : this.direccion,
            notas != null ? notas : this.notas,
            this.createdAt,  // createdAt inmutable
            now  // updatedAt se actualiza
        );
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getNotas() {
        return notas;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Contact contact = (Contact) o;
        return Objects.equals(id, contact.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Contact{id=%s, nombre='%s', email='%s', telefono='%s'}", 
                           id, nombre, email, telefono);
    }
}

