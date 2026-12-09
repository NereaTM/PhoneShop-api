package com.nertom.tiendamoviles.domain.exception;

public class ColorOptionNotFoundException extends RuntimeException {
    public ColorOptionNotFoundException(final String phoneId, final String colorName) {
        super("Teléfono con id " + phoneId + ": color " + colorName + " no encontrado");
    }
}
