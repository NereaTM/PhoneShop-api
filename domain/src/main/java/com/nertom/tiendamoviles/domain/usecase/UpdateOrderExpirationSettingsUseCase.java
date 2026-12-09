package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.OrderExpirationSettings;

/**
 * PUERTO ENTRADA - cambia en caliente la configuración de caducidad de pedidos
 */
public interface UpdateOrderExpirationSettingsUseCase {
    /**
     * @param settings configuración nueva
     * @return la configuración guardada
     */
    OrderExpirationSettings updateSettings(OrderExpirationSettings settings);
}
