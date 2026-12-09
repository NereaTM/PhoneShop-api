package com.nertom.tiendamoviles.domain.entity;

import lombok.Builder;
import lombok.Value;

/**
 * Value object de un item del carrito enviado desde el front
 */
@Value
@Builder
public class CartItem {
    String phoneId;
    String colorName;
    String storageCapacity;
    Integer quantity;
}
