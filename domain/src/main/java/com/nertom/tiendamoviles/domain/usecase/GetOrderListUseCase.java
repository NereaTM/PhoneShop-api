package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.Order;
import java.util.List;

/**
 * PUERTO ENTRADA - obtiene el listado de todos los pedidos
 */
public interface GetOrderListUseCase {
    /**
     * @return lista los pedidos
     */
    List<Order> getOrderList();
}
