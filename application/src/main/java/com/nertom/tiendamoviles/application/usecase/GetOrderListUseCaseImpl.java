package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.repository.OrderRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.GetOrderListUseCase;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - obtiene el listado de todos los pedidos desde el repositorio
 */
public class GetOrderListUseCaseImpl implements GetOrderListUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(GetOrderListUseCaseImpl.class);

    private final OrderRepositoryPort orderRepositoryPort;

    public GetOrderListUseCaseImpl(final OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public List<Order> getOrderList() {
        LOG.debug("Get order list");
        return this.orderRepositoryPort.findAll();
    }
}
