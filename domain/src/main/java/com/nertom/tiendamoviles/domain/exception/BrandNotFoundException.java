package com.nertom.tiendamoviles.domain.exception;

public class BrandNotFoundException extends RuntimeException {

    public BrandNotFoundException(final String brand) {
        super("Marca no encontrada en el listado: " + brand);
    }
}
