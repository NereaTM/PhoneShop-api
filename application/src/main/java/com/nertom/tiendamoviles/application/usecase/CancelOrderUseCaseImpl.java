package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.exception.OrderNotFoundException;
import com.nertom.tiendamoviles.domain.repository.OrderRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.CancelOrderUseCase;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - cancela un pedido pendiente de pago
 */
public class CancelOrderUseCaseImpl implements CancelOrderUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(CancelOrderUseCaseImpl.class);

    private final OrderRepositoryPort orderRepositoryPort;

    public CancelOrderUseCaseImpl(final OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public Order cancelOrder(final UUID id) {
        LOG.debug("Cancel order, id {}", id);
        final var order = this.orderRepositoryPort.findById(id);
        if (order == null) {
            throw new OrderNotFoundException(id);
        }
        final Order cancelledOrder = order.cancel();
        return this.orderRepositoryPort.updateOrderStatus(cancelledOrder);
    }
}
