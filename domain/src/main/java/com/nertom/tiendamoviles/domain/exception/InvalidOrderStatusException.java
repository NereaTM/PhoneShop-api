package com.nertom.tiendamoviles.domain.exception;

import com.nertom.tiendamoviles.domain.entity.OrderStatus;
import java.util.UUID;

public class InvalidOrderStatusException extends RuntimeException {
    public InvalidOrderStatusException(final UUID orderId, final OrderStatus currentStatus, final String action) {
        super("No se puede " + action + " el pedido con id " + orderId + " porque su estado es "
                + currentStatus.name().toLowerCase() + ", el pedido debe estar pendiente de pago");
    }
}
