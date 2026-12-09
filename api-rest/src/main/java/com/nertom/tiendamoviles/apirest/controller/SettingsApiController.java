package com.nertom.tiendamoviles.apirest.controller;

import com.nertom.tiendamoviles.apirest.api.SettingsApi;
import com.nertom.tiendamoviles.apirest.dto.OrderExpirationSettingsDTO;
import com.nertom.tiendamoviles.apirest.mapper.RestOrderExpirationSettingsMapper;
import com.nertom.tiendamoviles.domain.entity.OrderExpirationSettings;
import com.nertom.tiendamoviles.domain.usecase.GetOrderExpirationSettingsUseCase;
import com.nertom.tiendamoviles.domain.usecase.UpdateOrderExpirationSettingsUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * ADAPTADOR DE ENTRADA - endpoints del panel para la configuración de caducidad de pedidos
 */
@RestController
public class SettingsApiController implements SettingsApi {

    private final GetOrderExpirationSettingsUseCase getOrderExpirationSettingsUseCase;
    private final UpdateOrderExpirationSettingsUseCase updateOrderExpirationSettingsUseCase;
    private final RestOrderExpirationSettingsMapper settingsMapper;

    public SettingsApiController(
            final GetOrderExpirationSettingsUseCase getOrderExpirationSettingsUseCase,
            final UpdateOrderExpirationSettingsUseCase updateOrderExpirationSettingsUseCase,
            final RestOrderExpirationSettingsMapper settingsMapper) {
        this.getOrderExpirationSettingsUseCase = getOrderExpirationSettingsUseCase;
        this.updateOrderExpirationSettingsUseCase = updateOrderExpirationSettingsUseCase;
        this.settingsMapper = settingsMapper;
    }

    @Override
    public ResponseEntity<OrderExpirationSettingsDTO> getOrderExpirationSettings() {
        final OrderExpirationSettings settings = this.getOrderExpirationSettingsUseCase.getSettings();
        return ResponseEntity.ok(this.settingsMapper.asOrderExpirationSettingsDto(settings));
    }

    @Override
    public ResponseEntity<OrderExpirationSettingsDTO> updateOrderExpirationSettings(
            final OrderExpirationSettingsDTO orderExpirationSettingsDTO) {
        final OrderExpirationSettings newSettings = this.settingsMapper.toDomainEntity(orderExpirationSettingsDTO);
        final OrderExpirationSettings savedSettings =
                this.updateOrderExpirationSettingsUseCase.updateSettings(newSettings);
        return ResponseEntity.ok(this.settingsMapper.asOrderExpirationSettingsDto(savedSettings));
    }
}
