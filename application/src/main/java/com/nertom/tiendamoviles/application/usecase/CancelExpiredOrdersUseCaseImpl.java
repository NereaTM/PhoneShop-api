package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.repository.OrderExpirationSettingsRepositoryPort;
import com.nertom.tiendamoviles.domain.repository.OrderRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.CancelExpiredOrdersUseCase;
import java.time.LocalDateTime;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - cancela los pedidos pendientes de pago cuando supera el tiempo de caducidad
 */
public class CancelExpiredOrdersUseCaseImpl implements CancelExpiredOrdersUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(CancelExpiredOrdersUseCaseImpl.class);

    private final OrderRepositoryPort orderRepositoryPort;

    private final OrderExpirationSettingsRepositoryPort settingsRepositoryPort;

    public CancelExpiredOrdersUseCaseImpl(
            final OrderRepositoryPort orderRepositoryPort,
            final OrderExpirationSettingsRepositoryPort settingsRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
        this.settingsRepositoryPort = settingsRepositoryPort;
    }

    @Override
    public void cancelExpiredOrders() {
        final long expirationMinutes = this.settingsRepositoryPort.getSettings().getExpirationMinutes();
        final LocalDateTime limit = LocalDateTime.now().minusMinutes(expirationMinutes);
        final List<Order> expiredOrders = this.orderRepositoryPort.findExpiredPendingOrders(limit);
        LOG.debug("Cancel expired orders, limit {}, found {}", limit, expiredOrders.size());
        for (final Order order : expiredOrders) {
            this.orderRepositoryPort.updateOrderStatus(order.cancel());
        }
    }
}
