package com.nertom.tiendamoviles.apirest.mapper;

import com.nertom.tiendamoviles.apirest.dto.OrderExpirationSettingsDTO;
import com.nertom.tiendamoviles.domain.entity.OrderExpirationSettings;
import org.mapstruct.Mapper;

/**
 * MAPPER REST - convierte la configuración de caducidad entre dominio y DTO
 */
@Mapper(componentModel = "spring")
public interface RestOrderExpirationSettingsMapper {

    OrderExpirationSettingsDTO asOrderExpirationSettingsDto(OrderExpirationSettings settings);

    OrderExpirationSettings toDomainEntity(OrderExpirationSettingsDTO settingsDto);
}
