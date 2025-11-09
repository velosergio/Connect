package com.connect.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Colección inmutable de errores de validación.
 * Aplica SRP: única responsabilidad de almacenar mensajes de error.
 */
public class Errors {
    private final List<String> messages;

    private Errors(List<String> messages) {
        this.messages = Collections.unmodifiableList(new ArrayList<>(messages));
    }

    public static Errors empty() {
        return new Errors(Collections.emptyList());
    }

    public static Errors of(String... messages) {
        List<String> list = new ArrayList<>();
        for (String msg : messages) {
            if (msg != null && !msg.trim().isEmpty()) {
                list.add(msg);
            }
        }
        return new Errors(list);
    }

    public static Errors from(List<String> messages) {
        return new Errors(messages);
    }

    public Errors add(String message) {
        List<String> newMessages = new ArrayList<>(this.messages);
        if (message != null && !message.trim().isEmpty()) {
            newMessages.add(message);
        }
        return new Errors(newMessages);
    }

    public Errors combine(Errors other) {
        List<String> combined = new ArrayList<>(this.messages);
        combined.addAll(other.messages);
        return new Errors(combined);
    }

    public boolean isEmpty() {
        return messages.isEmpty();
    }

    public List<String> getMessages() {
        return messages;
    }

    public String format() {
        if (isEmpty()) {
            return "";
        }
        return String.join("\n", messages);
    }

    @Override
    public String toString() {
        return format();
    }
}

