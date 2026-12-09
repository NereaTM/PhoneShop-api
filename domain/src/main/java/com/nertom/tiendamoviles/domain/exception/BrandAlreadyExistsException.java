package com.nertom.tiendamoviles.domain.exception;

public class BrandAlreadyExistsException extends RuntimeException {
    public BrandAlreadyExistsException(final String brand) {
        super("La marca ya existe en el listado: " + brand);
    }
}
