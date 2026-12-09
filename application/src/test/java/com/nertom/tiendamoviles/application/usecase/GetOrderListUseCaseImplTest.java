package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.repository.OrderRepositoryPort;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Caso de uso: listado de pedidos")
public class GetOrderListUseCaseImplTest {

    @Mock
    private OrderRepositoryPort orderRepositoryPort;

    @InjectMocks
    private GetOrderListUseCaseImpl getOrderListUseCase;

    @Test
    @DisplayName("Devuelve los pedidos guardados")
    void getOrderList_conPedidos_ok() {
        List<Order> guardados = List.of(
                Order.builder().id(UUID.randomUUID()).build(),
                Order.builder().id(UUID.randomUUID()).build());
        when(orderRepositoryPort.findAll()).thenReturn(guardados);

        List<Order> resultado = getOrderListUseCase.getOrderList();

        assertSame(guardados, resultado);
    }

    @Test
    @DisplayName("Devuelve una lista vacía si no hay pedidos")
    void getOrderList_sinPedidos_listaVacia() {
        when(orderRepositoryPort.findAll()).thenReturn(List.of());

        List<Order> resultado = getOrderListUseCase.getOrderList();

        assertTrue(resultado.isEmpty());
    }
}
