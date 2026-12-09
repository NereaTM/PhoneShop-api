package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.Order;
import java.util.UUID;

/**
 * PUERTO ENTRADA - cancela un pedido pendiente de pago
 */
public interface CancelOrderUseCase {
    /**
     * @param id identificador del pedido
     * @return estado cancelado
     */
    Order cancelOrder(UUID id);
}
