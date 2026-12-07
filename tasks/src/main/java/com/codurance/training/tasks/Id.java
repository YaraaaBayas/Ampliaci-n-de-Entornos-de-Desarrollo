package com.codurance.training.tasks;

import java.util.Objects;

public final class Id {
    private final String value;

    public Id(String value) {
        if (value == null || !value.matches("^[a-zA-Z0-9]+$")) {
            throw new IllegalArgumentException("Id inválido: debe ser alfanumérico y sin espacios ni caracteres especiales.");
        }
        this.value = value;
    }

    public static Id fromLong(long value) {
        return new Id(String.valueOf(value));
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Id id = (Id) o;
        return Objects.equals(value, id.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}