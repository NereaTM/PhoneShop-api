package com.nertom.tiendamoviles.domain.exception;

public class StorageOptionNotFoundException extends RuntimeException {

    public StorageOptionNotFoundException(final String phoneId, final String capacity) {
        super("Teléfono id " + phoneId + ": almacenamiento " + capacity + " no encontrado");
    }
}
