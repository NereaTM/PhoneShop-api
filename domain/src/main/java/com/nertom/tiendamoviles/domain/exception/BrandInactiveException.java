package com.nertom.tiendamoviles.domain.exception;

public class BrandInactiveException extends RuntimeException {

    public BrandInactiveException(final String acronym) {
        super("La marca " + acronym + " está desactivada");
    }
}
