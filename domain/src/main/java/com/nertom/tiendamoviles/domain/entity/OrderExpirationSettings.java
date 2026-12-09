package com.nertom.tiendamoviles.domain.entity;

import lombok.Builder;
import lombok.Value;

/**
 * Configuración de la caducidad de pedidos: la pueden cambiar en caliente desde el panel
 */
@Value
@Builder
public class OrderExpirationSettings {
    long expirationMinutes;
    long checkIntervalSeconds;
}
