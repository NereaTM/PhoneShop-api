package com.nertom.tiendamoviles.infrastructure.repository;

import com.nertom.tiendamoviles.domain.entity.Order;
import java.util.List;
import org.mapstruct.Mapper;

/**
 * MAPPER JPA - convierte los pedidos del dominio en filas y al revés
 */
@Mapper
public interface JpaOrderMapper {

    OrderEntity toOrderEntity(Order order);

    Order toDomainEntity(OrderEntity orderEntity);

    List<Order> toDomainEntities(List<OrderEntity> orderEntities);
}
