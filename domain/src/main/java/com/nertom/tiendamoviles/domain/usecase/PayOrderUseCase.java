package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.Order;
import java.util.UUID;

/**
 * PUERTO ENTRADA - paga un pedido pendiente de pago
 */
public interface PayOrderUseCase {
    /**
     * @param id identificador del pedido
     * @return estado pagado
     */
    Order payOrder(UUID id);
}
