package com.nertom.tiendamoviles.domain.usecase;

/**
 * PUERTO ENTRADA - cancela los pedidos caducados
 */
public interface CancelExpiredOrdersUseCase {
    void cancelExpiredOrders();
}
