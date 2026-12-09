package com.nertom.tiendamoviles.infrastructure.repository;

import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.entity.OrderStatus;
import com.nertom.tiendamoviles.domain.repository.OrderRepositoryPort;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * ADAPTADOR DE SALIDA - implementa OrderRepositoryPort
 */
@Repository
public class JpaOrderRepositoryAdapter implements OrderRepositoryPort {

    private final OrderJpaRepository orderJpaRepository;
    private final JpaOrderMapper orderMapper;

    public JpaOrderRepositoryAdapter(final OrderJpaRepository orderJpaRepository, final JpaOrderMapper orderMapper) {
        this.orderJpaRepository = orderJpaRepository;
        this.orderMapper = orderMapper;
    }

    @Override
    @Transactional
    public Order createOrder(final Order order) {
        final var orderEntity = this.orderMapper.toOrderEntity(order);
        final var saved = this.orderJpaRepository.save(orderEntity);
        return this.orderMapper.toDomainEntity(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Order findById(final UUID id) {
        if (id == null) {
            return null;
        }
        return this.orderMapper.toDomainEntity(
                this.orderJpaRepository.findById(id).orElse(null));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> findAll() {
        return this.orderMapper.toDomainEntities(this.orderJpaRepository.findAll());
    }

    @Override
    @Transactional
    public Order updateOrderStatus(final Order order) {
        final var orderEntity = this.orderJpaRepository.findById(order.getId()).orElse(null);
        if (orderEntity == null) {
            return null;
        }
        orderEntity.setStatus(order.getStatus());
        return this.orderMapper.toDomainEntity(orderEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> findExpiredPendingOrders(final LocalDateTime limit) {
        return this.orderMapper.toDomainEntities(
                this.orderJpaRepository.findByStatusAndCreatedAtBefore(OrderStatus.PENDING_PAYMENT, limit));
    }
}
