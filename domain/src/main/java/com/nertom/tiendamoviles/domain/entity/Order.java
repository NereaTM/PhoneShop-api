package com.nertom.tiendamoviles.domain.entity;

import com.nertom.tiendamoviles.domain.exception.InvalidOrderStatusException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.Builder;
import lombok.Value;

/**
 * Pedido con sus líneas validadas, estado, IVA y totales
 */
@Value
@Builder(toBuilder = true)
public class Order {
    UUID id;
    OrderStatus status;
    LocalDateTime createdAt;
    List<OrderPhone> items;
    BigDecimal subtotal;
    BigDecimal taxRate;
    BigDecimal taxAmount;
    BigDecimal total;

    private static final BigDecimal TAX_RATE = new BigDecimal("0.21");

    public static Order create(final List<OrderPhone> items) {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (final OrderPhone item : items) {
            subtotal = subtotal.add(item.calculateLineSubtotal());
        }

        final BigDecimal taxAmount = subtotal.multiply(TAX_RATE).setScale(2, RoundingMode.HALF_UP);

        return Order.builder()
                .id(UUID.randomUUID())
                .status(OrderStatus.PENDING_PAYMENT)
                .createdAt(LocalDateTime.now())
                .items(items)
                .subtotal(subtotal)
                .taxRate(TAX_RATE)
                .taxAmount(taxAmount)
                .total(subtotal.add(taxAmount))
                .build();
    }

    public Order pay() {
        if (this.status != OrderStatus.PENDING_PAYMENT) {
            throw new InvalidOrderStatusException(this.id, this.status, "pagar");
        }
        return this.toBuilder().status(OrderStatus.PAID).build();
    }

    public Order cancel() {
        if (this.status != OrderStatus.PENDING_PAYMENT) {
            throw new InvalidOrderStatusException(this.id, this.status, "cancelar");
        }
        return this.toBuilder().status(OrderStatus.CANCELLED).build();
    }
}
