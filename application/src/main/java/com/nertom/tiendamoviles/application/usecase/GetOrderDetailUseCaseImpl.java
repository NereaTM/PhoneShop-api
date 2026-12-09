package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.exception.OrderNotFoundException;
import com.nertom.tiendamoviles.domain.repository.OrderRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.GetOrderDetailUseCase;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - obtiene un pedido por id y completa nombre e imagen de cada teléfono
 */
public class GetOrderDetailUseCaseImpl implements GetOrderDetailUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(GetOrderDetailUseCaseImpl.class);

    private final OrderRepositoryPort orderRepositoryPort;

    public GetOrderDetailUseCaseImpl(final OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public Order getOrderDetail(final UUID id) {
        LOG.debug("Get order detail, id {}", id);
        final var order = this.orderRepositoryPort.findById(id);
        if (order == null) {
            throw new OrderNotFoundException(id);
        }
        return order;
    }
}
