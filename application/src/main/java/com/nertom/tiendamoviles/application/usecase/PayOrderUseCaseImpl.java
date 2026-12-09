package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.exception.OrderNotFoundException;
import com.nertom.tiendamoviles.domain.repository.OrderRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.PayOrderUseCase;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - paga un pedido pendiente de pago
 */
public class PayOrderUseCaseImpl implements PayOrderUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(PayOrderUseCaseImpl.class);

    private final OrderRepositoryPort orderRepositoryPort;

    public PayOrderUseCaseImpl(final OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public Order payOrder(final UUID id) {
        LOG.debug("Pay order, id {}", id);
        final var order = this.orderRepositoryPort.findById(id);
        if (order == null) {
            throw new OrderNotFoundException(id);
        }
        final Order paidOrder = order.pay();
        return this.orderRepositoryPort.updateOrderStatus(paidOrder);
    }
}
