package com.nertom.tiendamoviles.apirest.mapper;

import com.nertom.tiendamoviles.apirest.dto.*;
import com.nertom.tiendamoviles.domain.entity.CartItem;
import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.entity.OrderPhone;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

/**
 * MAPPER REST - convierte las peticiones de pedido al dominio y los pedidos en DTOs
 */
@Mapper
public interface RestOrderMapper {
    List<OrderListItemDTO> asOrderListItemDtos(List<Order> orders);

    List<CartItem> asCartItems(List<OrderPhoneRequestDTO> orderPhoneRequestDTOs);

    @Mapping(target = "orderId", source = "id")
    @Mapping(target = "createdAt", source = "createdAt", qualifiedByName = "toOffsetDateTime")
    @Mapping(target = "total", source = "total", qualifiedByName = "toCents")
    OrderListItemDTO asOrderListItemDto(Order order);

    @Mapping(target = "phoneId", source = "id")
    @Mapping(target = "colorName", source = "colorOption")
    @Mapping(target = "storageCapacity", source = "storageOption")
    CartItem asCartItem(OrderPhoneRequestDTO orderPhoneRequestDTO);

    @Mapping(target = "orderId", source = "id")
    @Mapping(target = "createdAt", source = "createdAt", qualifiedByName = "toOffsetDateTime")
    @Mapping(target = "subtotal", source = "subtotal", qualifiedByName = "toCents")
    @Mapping(target = "taxRate", source = "taxRate", qualifiedByName = "toPercentage")
    @Mapping(target = "taxAmount", source = "taxAmount", qualifiedByName = "toCents")
    @Mapping(target = "total", source = "total", qualifiedByName = "toCents")
    OrderResponseDTO asOrderResponseDto(Order order);

    @Mapping(target = "id", source = "phoneId")
    @Mapping(target = "colorOption", source = "color")
    @Mapping(target = "storageOption", source = "storage")
    @Mapping(target = "unitPrice", source = "price", qualifiedByName = "toCents")
    @Mapping(target = "lineSubtotal", expression = "java(toCents(orderPhone.calculateLineSubtotal()))")
    OrderPhoneResponseDTO asOrderPhoneResponseDto(OrderPhone orderPhone);

    @Named("toOffsetDateTime")
    default OffsetDateTime toOffsetDateTime(final LocalDateTime dateTime) {
        return dateTime.atZone(ZoneId.systemDefault()).toOffsetDateTime();
    }

    @Named("toCents")
    default Integer toCents(final BigDecimal amount) {
        return amount.movePointRight(2).intValueExact();
    }

    @Named("toPercentage")
    default Integer toPercentage(final BigDecimal rate) {
        return rate.movePointRight(2).intValueExact();
    }
}
