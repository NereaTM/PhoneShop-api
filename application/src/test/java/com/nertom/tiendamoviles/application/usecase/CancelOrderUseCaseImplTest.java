package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.entity.OrderStatus;
import com.nertom.tiendamoviles.domain.exception.InvalidOrderStatusException;
import com.nertom.tiendamoviles.domain.exception.OrderNotFoundException;
import com.nertom.tiendamoviles.domain.repository.OrderRepositoryPort;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Caso de uso: cancelar pedido")
public class CancelOrderUseCaseImplTest {

    @Mock
    private OrderRepositoryPort orderRepositoryPort;

    @InjectMocks
    private CancelOrderUseCaseImpl cancelOrderUseCase;

    @Test
    @DisplayName("Cancela el pedido pendiente de pago")
    void cancelOrder_pendientePago_ok() {
        UUID id = UUID.randomUUID();
        Order guardado =
                Order.builder().id(id).status(OrderStatus.PENDING_PAYMENT).build();
        when(orderRepositoryPort.findById(id)).thenReturn(guardado);
        when(orderRepositoryPort.updateOrderStatus(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Order resultado = cancelOrderUseCase.cancelOrder(id);
        assertEquals(OrderStatus.CANCELLED, resultado.getStatus());
        assertEquals(id, resultado.getId());
        verify(orderRepositoryPort).updateOrderStatus(argThat(o -> o.getStatus() == OrderStatus.CANCELLED));
    }

    @Test
    @DisplayName("Lanza OrderNotFoundException si el pedido no existe")
    void cancelOrder_noExiste_lanzaExcepcion() {
        UUID id = UUID.randomUUID();
        when(orderRepositoryPort.findById(id)).thenReturn(null);

        assertThrows(OrderNotFoundException.class, () -> cancelOrderUseCase.cancelOrder(id));
        verify(orderRepositoryPort, never()).updateOrderStatus(any());
    }

    @Test
    @DisplayName("Lanza InvalidOrderStatusException si el pedido está pagado")
    void cancelOrder_pagado_lanzaExcepcion() {
        UUID id = UUID.randomUUID();
        Order guardado = Order.builder().id(id).status(OrderStatus.PAID).build();
        when(orderRepositoryPort.findById(id)).thenReturn(guardado);

        assertThrows(InvalidOrderStatusException.class, () -> cancelOrderUseCase.cancelOrder(id));
        verify(orderRepositoryPort, never()).updateOrderStatus(any());
    }
}
