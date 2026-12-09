package com.nertom.tiendamoviles.infrastructure.repository;

import com.nertom.tiendamoviles.domain.entity.OrderExpirationSettings;
import com.nertom.tiendamoviles.domain.repository.OrderExpirationSettingsRepositoryPort;
import java.util.concurrent.atomic.AtomicReference;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

/**
 * ADAPTADOR DE SALIDA - implementa OrderExpirationSettingsRepositoryPort guardando la configuración en memoria
 */
@Repository
public class InMemoryOrderExpirationSettingsAdapter implements OrderExpirationSettingsRepositoryPort {

    private final AtomicReference<OrderExpirationSettings> settings;

    public InMemoryOrderExpirationSettingsAdapter(
            @Value("${orders.expiration-minutes}") final long expirationMinutes,
            @Value("${orders.check-interval-seconds}") final long checkIntervalSeconds) {
        this.settings = new AtomicReference<>(OrderExpirationSettings.builder()
                .expirationMinutes(expirationMinutes)
                .checkIntervalSeconds(checkIntervalSeconds)
                .build());
    }

    @Override
    public OrderExpirationSettings getSettings() {
        return this.settings.get();
    }

    @Override
    public OrderExpirationSettings updateSettings(final OrderExpirationSettings newSettings) {
        this.settings.set(newSettings);
        return newSettings;
    }
}
