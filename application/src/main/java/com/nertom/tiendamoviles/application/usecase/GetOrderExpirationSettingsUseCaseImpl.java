package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.OrderExpirationSettings;
import com.nertom.tiendamoviles.domain.repository.OrderExpirationSettingsRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.GetOrderExpirationSettingsUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - devuelve la configuración de caducidad de pedidos vigente
 */
public class GetOrderExpirationSettingsUseCaseImpl implements GetOrderExpirationSettingsUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(GetOrderExpirationSettingsUseCaseImpl.class);

    private final OrderExpirationSettingsRepositoryPort settingsRepositoryPort;

    public GetOrderExpirationSettingsUseCaseImpl(final OrderExpirationSettingsRepositoryPort settingsRepositoryPort) {
        this.settingsRepositoryPort = settingsRepositoryPort;
    }

    @Override
    public OrderExpirationSettings getSettings() {
        LOG.debug("Get order expiration settings");
        return this.settingsRepositoryPort.getSettings();
    }
}
