package com.connect.serialization;

import com.connect.common.Result;
import com.connect.domain.Contact;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.util.ArrayList;
import java.util.List;

/**
 * Serializador JSON para contactos.
 * Aplica SRP: única responsabilidad de serializar/deserializar JSON.
 */
public class JsonContactSerializer implements ContactSerializer {
    private final ObjectMapper objectMapper;

    public JsonContactSerializer() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Override
    public Result<String> serialize(List<Contact> contacts) {
        try {
            String json = objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValueAsString(contacts);
            return Result.success(json);
        } catch (Exception e) {
            return Result.failure("Error al serializar a JSON: " + e.getMessage());
        }
    }

    @Override
    public Result<List<Contact>> deserialize(String content) {
        try {
            if (content == null || content.trim().isEmpty()) {
                return Result.success(new ArrayList<>());
            }

            List<Contact> contacts = objectMapper.readValue(
                    content,
                    new TypeReference<List<Contact>>() {}
            );
            return Result.success(contacts);
        } catch (Exception e) {
            return Result.failure("Error al deserializar JSON: " + e.getMessage());
        }
    }
}

