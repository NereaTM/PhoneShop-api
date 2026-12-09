package com.nertom.tiendamoviles.domain.exception;

public class PhoneAlreadyExistsException extends RuntimeException {

    public PhoneAlreadyExistsException(final String id) {
        super("Ya existe un teléfono con id " + id);
    }
}
