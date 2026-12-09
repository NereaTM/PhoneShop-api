package com.nertom.tiendamoviles.domain.entity;

import static org.junit.jupiter.api.Assertions.*;

import com.nertom.tiendamoviles.domain.exception.InvalidOrderStatusException;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Dominio: creación y cambio de estado del pedido")
public class OrderTest {

    @Test
    @DisplayName("Crea el pedido pendiente de pago con subtotal, IVA y total")
    void create_lineasValidas_ok() {
        List<OrderPhone> items = List.of(
                OrderPhone.builder().quantity(2).price(new BigDecimal("100.00")).build(),
                OrderPhone.builder().quantity(1).price(new BigDecimal("300.00")).build());

        Order resultado = Order.create(items);

        assertNotNull(resultado.getId());
        assertNotNull(resultado.getCreatedAt());
        assertEquals(OrderStatus.PENDING_PAYMENT, resultado.getStatus());
        assertEquals(items, resultado.getItems());

        // 500 + 21% IVA (500+105=605)
        assertEquals(new BigDecimal("500.00"), resultado.getSubtotal());
        assertEquals(new BigDecimal("0.21"), resultado.getTaxRate());
        assertEquals(new BigDecimal("105.00"), resultado.getTaxAmount());
        assertEquals(new BigDecimal("605.00"), resultado.getTotal());
    }

    @Test
    @DisplayName("Paga el pedido si está pendiente de pago")
    void pay_pendientePago_ok() {
        UUID id = UUID.randomUUID();
        Order order = Order.builder().id(id).status(OrderStatus.PENDING_PAYMENT).build();

        Order resultado = order.pay();

        assertEquals(OrderStatus.PAID, resultado.getStatus());
        assertEquals(id, resultado.getId());
    }

    @Test
    @DisplayName("Lanza Exception si se paga un pedido ya pagado")
    void pay_pagado_lanzaExcepcion() {
        Order order =
                Order.builder().id(UUID.randomUUID()).status(OrderStatus.PAID).build();

        assertThrows(InvalidOrderStatusException.class, () -> order.pay());
    }

    @Test
    @DisplayName("Lanza Exception si se paga un pedido cancelado")
    void pay_cancelado_lanzaExcepcion() {
        Order order = Order.builder()
                .id(UUID.randomUUID())
                .status(OrderStatus.CANCELLED)
                .build();

        assertThrows(InvalidOrderStatusException.class, () -> order.pay());
    }

    @Test
    @DisplayName("Cancela el pedido si está pendiente de pago")
    void cancel_pendientePago_ok() {
        UUID id = UUID.randomUUID();
        Order order = Order.builder().id(id).status(OrderStatus.PENDING_PAYMENT).build();

        Order resultado = order.cancel();

        assertEquals(OrderStatus.CANCELLED, resultado.getStatus());
        assertEquals(id, resultado.getId());
    }

    @Test
    @DisplayName("Lanza Exception si se cancela un pedido pagado")
    void cancel_pagado_lanzaExcepcion() {
        Order order =
                Order.builder().id(UUID.randomUUID()).status(OrderStatus.PAID).build();

        assertThrows(InvalidOrderStatusException.class, () -> order.cancel());
    }

    @Test
    @DisplayName("Lanza Exception si se cancela un pedido ya cancelado")
    void cancel_cancelado_lanzaExcepcion() {
        Order order = Order.builder()
                .id(UUID.randomUUID())
                .status(OrderStatus.CANCELLED)
                .build();

        assertThrows(InvalidOrderStatusException.class, () -> order.cancel());
    }
}
