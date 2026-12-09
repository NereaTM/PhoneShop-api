package com.nertom.tiendamoviles.domain.exception;

public class PhoneNotFoundException extends RuntimeException {

    public PhoneNotFoundException(final String id) {
        super("Teléfono no encontrado con id " + id);
    }
}
