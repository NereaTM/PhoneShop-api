package com.nertom.tiendamoviles.domain.repository;

import com.nertom.tiendamoviles.domain.entity.OrderExpirationSettings;

/**
 * PUERTO SALIDA - lee y guarda la configuración de caducidad de pedidos
 */
public interface OrderExpirationSettingsRepositoryPort {
    /**
     * @return la configuración actual
     */
    OrderExpirationSettings getSettings();

    /**
     * @param settings configuración nueva
     * @return la configuración guardada
     */
    OrderExpirationSettings updateSettings(OrderExpirationSettings settings);
}
