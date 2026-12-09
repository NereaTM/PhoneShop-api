package com.nertom.tiendamoviles.application.usecase;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.entity.OrderExpirationSettings;
import com.nertom.tiendamoviles.domain.entity.OrderStatus;
import com.nertom.tiendamoviles.domain.repository.OrderExpirationSettingsRepositoryPort;
import com.nertom.tiendamoviles.domain.repository.OrderRepositoryPort;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Caso de uso: cancelar pedidos caducados")
public class CancelExpiredOrdersUseCaseImplTest {

    private static final long EXPIRATION_MINUTES = 1440;

    @Mock
    private OrderRepositoryPort orderRepositoryPort;

    @Mock
    private OrderExpirationSettingsRepositoryPort settingsRepositoryPort;

    private CancelExpiredOrdersUseCaseImpl cancelExpiredOrdersUseCase;

    @BeforeEach
    void setUp() {
        cancelExpiredOrdersUseCase = new CancelExpiredOrdersUseCaseImpl(orderRepositoryPort, settingsRepositoryPort);
        when(settingsRepositoryPort.getSettings())
                .thenReturn(OrderExpirationSettings.builder()
                        .expirationMinutes(EXPIRATION_MINUTES)
                        .checkIntervalSeconds(60)
                        .build());
    }

    @Test
    @DisplayName("Cancela y guarda cada pedido caducado")
    void cancelExpiredOrders_conCaducados_ok() {
        List<Order> caducados = List.of(
                Order.builder()
                        .id(UUID.randomUUID())
                        .status(OrderStatus.PENDING_PAYMENT)
                        .build(),
                Order.builder()
                        .id(UUID.randomUUID())
                        .status(OrderStatus.PENDING_PAYMENT)
                        .build());
        when(orderRepositoryPort.findExpiredPendingOrders(any())).thenReturn(caducados);

        cancelExpiredOrdersUseCase.cancelExpiredOrders();

        verify(orderRepositoryPort, times(2)).updateOrderStatus(argThat(o -> o.getStatus() == OrderStatus.CANCELLED));
    }

    @Test
    @DisplayName("No guarda nada si no hay pedidos caducados")
    void cancelExpiredOrders_sinCaducados_noGuarda() {
        when(orderRepositoryPort.findExpiredPendingOrders(any())).thenReturn(List.of());

        cancelExpiredOrdersUseCase.cancelExpiredOrders();

        verify(orderRepositoryPort, never()).updateOrderStatus(any());
    }
}
