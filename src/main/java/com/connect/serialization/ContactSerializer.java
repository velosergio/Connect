package com.connect.serialization;

import com.connect.common.Result;
import com.connect.domain.Contact;
import java.util.List;

/**
 * Interfaz para serializadores de contactos.
 * Aplica ISP: interfaz pequeña y específica.
 * Aplica OCP: nuevos formatos se agregan implementando esta interfaz sin modificar código existente.
 */
public interface ContactSerializer {
    /**
     * Serializa una lista de contactos a formato de archivo.
     */
    Result<String> serialize(List<Contact> contacts);

    /**
     * Deserializa contenido de archivo a una lista de contactos.
     */
    Result<List<Contact>> deserialize(String content);
}

