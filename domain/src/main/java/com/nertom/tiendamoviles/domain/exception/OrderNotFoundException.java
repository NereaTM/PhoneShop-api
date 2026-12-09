package com.nertom.tiendamoviles.domain.exception;

import java.util.UUID;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(UUID id) {
        super("Pedido con id " + id + " no encontrado");
    }
}
