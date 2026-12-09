package com.nertom.tiendamoviles.domain.repository;

import com.nertom.tiendamoviles.domain.entity.Order;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * PUERTO SALIDA - para acceder a los pedidos
 */
public interface OrderRepositoryPort {
    /**
     * @param order pedido
     * @return el pedido guardado
     */
    Order createOrder(Order order);

    /**
     * @param id id del pedido
     * @return el pedido o null si no existe
     */
    Order findById(UUID id);

    /**
     * @return todos los pedidos
     */
    List<Order> findAll();

    /**
     * @param order pedido con el estado nuevo
     * @return el pedido actualizado
     */
    Order updateOrderStatus(Order order);

    /**
     * @param limit fecha y hora límite de creación
     * @return pedidos pendientes de pago creados antes del límite
     */
    List<Order> findExpiredPendingOrders(LocalDateTime limit);
}
