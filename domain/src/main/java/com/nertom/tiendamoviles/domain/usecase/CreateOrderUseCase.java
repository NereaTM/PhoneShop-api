package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.CartItem;
import com.nertom.tiendamoviles.domain.entity.Order;
import java.util.List;

/**
 * PUERTO ENTRADA - crea un pedido pendiente de pago
 */
public interface CreateOrderUseCase {
    /**
     * @param items datos que envia el front
     * @return el pedido guardado como pendiente de pago
     */
    Order createOrder(List<CartItem> items);
}
