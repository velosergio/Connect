package com.connect.common;

/**
 * Resultado tipado que representa éxito o error.
 * Aplica SRP: única responsabilidad de encapsular resultado de operaciones.
 * 
 * @param <T> Tipo del valor en caso de éxito
 */
public class Result<T> {
    private final T value;
    private final Errors errors;
    private final boolean success;

    private Result(T value, Errors errors, boolean success) {
        this.value = value;
        this.errors = errors == null ? Errors.empty() : errors;
        this.success = success;
    }

    public static <T> Result<T> success(T value) {
        return new Result<>(value, Errors.empty(), true);
    }

    public static <T> Result<T> failure(String error) {
        return new Result<>(null, Errors.of(error), false);
    }

    public static <T> Result<T> failure(Errors errors) {
        return new Result<>(null, errors, false);
    }

    public boolean isSuccess() {
        return success;
    }

    public boolean isFailure() {
        return !success;
    }

    public T getValue() {
        if (!success) {
            throw new IllegalStateException("No se puede obtener valor de un resultado fallido");
        }
        return value;
    }

    public Errors getErrors() {
        return errors;
    }

    public T getValueOrNull() {
        return value;
    }
}

