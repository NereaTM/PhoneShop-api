package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.OrderExpirationSettings;
import com.nertom.tiendamoviles.domain.repository.OrderExpirationSettingsRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.UpdateOrderExpirationSettingsUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - cambia en caliente la configuración de caducidad de pedidos
 */
public class UpdateOrderExpirationSettingsUseCaseImpl implements UpdateOrderExpirationSettingsUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(UpdateOrderExpirationSettingsUseCaseImpl.class);

    private final OrderExpirationSettingsRepositoryPort settingsRepositoryPort;

    public UpdateOrderExpirationSettingsUseCaseImpl(
            final OrderExpirationSettingsRepositoryPort settingsRepositoryPort) {
        this.settingsRepositoryPort = settingsRepositoryPort;
    }

    @Override
    public OrderExpirationSettings updateSettings(final OrderExpirationSettings settings) {
        LOG.info(
                "Update order expiration settings, expirationMinutes {}, checkIntervalSeconds {}",
                settings.getExpirationMinutes(),
                settings.getCheckIntervalSeconds());
        return this.settingsRepositoryPort.updateSettings(settings);
    }
}
