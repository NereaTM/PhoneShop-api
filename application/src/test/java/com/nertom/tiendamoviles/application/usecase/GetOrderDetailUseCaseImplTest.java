package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.entity.OrderPhone;
import com.nertom.tiendamoviles.domain.exception.OrderNotFoundException;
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
@DisplayName("Caso de uso: detalle de pedido")
public class GetOrderDetailUseCaseImplTest {

    @Mock
    private OrderRepositoryPort orderRepositoryPort;

    @InjectMocks
    private GetOrderDetailUseCaseImpl getOrderDetailUseCase;

    @Test
    @DisplayName("Devuelve el pedido con nombre e imagen de cada teléfono si existe")
    void getOrderDetail_existe_ok() {
        UUID id = UUID.randomUUID();
        Order guardado = Order.builder()
                .id(id)
                .items(List.of(
                        OrderPhone.builder().phoneId("SMG-A35").color("Black").build()))
                .build();
        when(orderRepositoryPort.findById(id)).thenReturn(guardado);

        Order resultado = getOrderDetailUseCase.getOrderDetail(id);

        assertSame(guardado, resultado);
    }

    @Test
    @DisplayName("Lanza OrderNotFoundException si el pedido no existe")
    void getOrderDetail_noExiste_lanzaExcepcion() {
        UUID id = UUID.randomUUID();
        when(orderRepositoryPort.findById(id)).thenReturn(null);

        assertThrows(OrderNotFoundException.class, () -> getOrderDetailUseCase.getOrderDetail(id));
    }
}
