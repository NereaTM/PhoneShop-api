package com.nertom.tiendamoviles.infrastructure.repository;

import com.nertom.tiendamoviles.domain.entity.OrderStatus;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * REPOSITORIO JPA - acceso a la tabla de pedidos
 */
public interface OrderJpaRepository extends JpaRepository<OrderEntity, UUID> {

    List<OrderEntity> findByStatusAndCreatedAtBefore(OrderStatus status, LocalDateTime createdAt);
}
