package com.nertom.tiendamoviles.domain.entity;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Value;

/**
 * Línea de un pedido con sus datos completos
 */
@Value
@Builder(toBuilder = true)
public class OrderPhone {
    Long id;
    String phoneId;
    String color;
    String storage;
    Integer quantity;
    BigDecimal price;
    String name;
    String imageUrl;

    public BigDecimal calculateLineSubtotal() {
        return this.price.multiply(BigDecimal.valueOf(this.quantity));
    }
}
