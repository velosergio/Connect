package com.connect.serialization;

import com.connect.common.Result;
import com.connect.domain.Contact;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Serializador CSV para contactos.
 * Aplica SRP: única responsabilidad de serializar/deserializar CSV.
 */
public class CsvContactSerializer implements ContactSerializer {
    private static final String CSV_SEPARATOR = ",";
    private static final String CSV_QUOTE = "\"";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_INSTANT;

    @Override
    public Result<String> serialize(List<Contact> contacts) {
        try {
            StringBuilder sb = new StringBuilder();
            
            // Encabezados
            sb.append("id,nombre,telefono,email,direccion,notas,createdAt,updatedAt\n");
            
            // Datos
            for (Contact contact : contacts) {
                sb.append(escapeCsv(contact.getId().toString())).append(CSV_SEPARATOR);
                sb.append(escapeCsv(contact.getNombre())).append(CSV_SEPARATOR);
                sb.append(escapeCsv(contact.getTelefono())).append(CSV_SEPARATOR);
                sb.append(escapeCsv(contact.getEmail())).append(CSV_SEPARATOR);
                sb.append(escapeCsv(contact.getDireccion())).append(CSV_SEPARATOR);
                sb.append(escapeCsv(contact.getNotas())).append(CSV_SEPARATOR);
                sb.append(escapeCsv(formatInstant(contact.getCreatedAt()))).append(CSV_SEPARATOR);
                sb.append(escapeCsv(formatInstant(contact.getUpdatedAt()))).append("\n");
            }
            
            return Result.success(sb.toString());
        } catch (Exception e) {
            return Result.failure("Error al serializar a CSV: " + e.getMessage());
        }
    }

    @Override
    public Result<List<Contact>> deserialize(String content) {
        try {
            if (content == null || content.trim().isEmpty()) {
                return Result.success(new ArrayList<>());
            }

            String[] lines = content.split("\n");
            if (lines.length < 2) {
                return Result.success(new ArrayList<>());
            }

            // Saltar encabezado
            List<Contact> contacts = new ArrayList<>();
            for (int i = 1; i < lines.length; i++) {
                String line = lines[i].trim();
                if (line.isEmpty()) continue;

                String[] fields = parseCsvLine(line);
                if (fields.length < 8) {
                    return Result.failure("Línea CSV inválida (faltan campos): " + line);
                }

                try {
                    Long id = Long.parseLong(fields[0]);
                    String nombre = unescapeCsv(fields[1]);
                    String telefono = unescapeCsv(fields[2]);
                    String email = unescapeCsv(fields[3]);
                    String direccion = unescapeCsv(fields[4]);
                    String notas = unescapeCsv(fields[5]);
                    Instant createdAt = parseInstant(fields[6]);
                    Instant updatedAt = parseInstant(fields[7]);

                    Contact contact = Contact.create(id, nombre, telefono, email, 
                                                    direccion, notas, createdAt, updatedAt);
                    contacts.add(contact);
                } catch (Exception e) {
                    return Result.failure("Error al parsear contacto en línea " + (i + 1) + ": " + e.getMessage());
                }
            }

            return Result.success(contacts);
        } catch (Exception e) {
            return Result.failure("Error al deserializar CSV: " + e.getMessage());
        }
    }

    private String escapeCsv(String value) {
        if (value == null) {
            return "";
        }
        // Si contiene comas, comillas o saltos de línea, envolver en comillas
        if (value.contains(CSV_SEPARATOR) || value.contains(CSV_QUOTE) || value.contains("\n")) {
            return CSV_QUOTE + value.replace(CSV_QUOTE, CSV_QUOTE + CSV_QUOTE) + CSV_QUOTE;
        }
        return value;
    }

    private String unescapeCsv(String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        // Remover comillas externas si existen
        if (value.startsWith(CSV_QUOTE) && value.endsWith(CSV_QUOTE)) {
            value = value.substring(1, value.length() - 1);
            value = value.replace(CSV_QUOTE + CSV_QUOTE, CSV_QUOTE);
        }
        return value.isEmpty() ? null : value;
    }

    private String[] parseCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder currentField = new StringBuilder();

        for (char c : line.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                fields.add(currentField.toString());
                currentField = new StringBuilder();
            } else {
                currentField.append(c);
            }
        }
        fields.add(currentField.toString());

        return fields.toArray(new String[0]);
    }

    private String formatInstant(Instant instant) {
        return instant != null ? DATE_FORMATTER.format(instant) : "";
    }

    private Instant parseInstant(String value) {
        if (value == null || value.trim().isEmpty()) {
            return Instant.now();
        }
        try {
            return Instant.parse(value);
        } catch (Exception e) {
            return Instant.now();
        }
    }
}

