package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.OrderExpirationSettings;

/**
 * PUERTO ENTRADA - consulta la configuración de caducidad de pedidos
 */
public interface GetOrderExpirationSettingsUseCase {
    /**
     * @return la configuración actual
     */
    OrderExpirationSettings getSettings();
}
