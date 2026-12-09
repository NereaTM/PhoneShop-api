package com.nertom.tiendamoviles.apirest.controller;

import com.nertom.tiendamoviles.apirest.api.OrderApi;
import com.nertom.tiendamoviles.apirest.dto.OrderListItemDTO;
import com.nertom.tiendamoviles.apirest.dto.OrderPhoneRequestDTO;
import com.nertom.tiendamoviles.apirest.dto.OrderResponseDTO;
import com.nertom.tiendamoviles.apirest.mapper.RestOrderMapper;
import com.nertom.tiendamoviles.domain.entity.CartItem;
import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.usecase.*;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * ADAPTADOR REST - traduce las peticiones HTTP /orders a los casos de uso
 */
@RestController
public class OrderApiController implements OrderApi {

    private final CreateOrderUseCase createOrderUseCase;
    private final GetOrderDetailUseCase getOrderDetailUseCase;
    private final GetOrderListUseCase getOrderListUseCase;
    private final PayOrderUseCase payOrderUseCase;
    private final CancelOrderUseCase cancelOrderUseCase;
    private final RestOrderMapper orderMapper;

    public OrderApiController(
            final CreateOrderUseCase createOrderUseCase,
            final GetOrderDetailUseCase getOrderDetailUseCase,
            final GetOrderListUseCase getOrderListUseCase,
            final PayOrderUseCase payOrderUseCase,
            final CancelOrderUseCase cancelOrderUseCase,
            final RestOrderMapper orderMapper) {
        this.createOrderUseCase = createOrderUseCase;
        this.getOrderDetailUseCase = getOrderDetailUseCase;
        this.getOrderListUseCase = getOrderListUseCase;
        this.payOrderUseCase = payOrderUseCase;
        this.cancelOrderUseCase = cancelOrderUseCase;
        this.orderMapper = orderMapper;
    }

    @Override
    public ResponseEntity<OrderResponseDTO> createOrder(final List<OrderPhoneRequestDTO> orderPhoneRequestDTO) {
        final List<CartItem> items = this.orderMapper.asCartItems(orderPhoneRequestDTO);
        final Order order = this.createOrderUseCase.createOrder(items);
        return ResponseEntity.status(HttpStatus.CREATED).body(this.orderMapper.asOrderResponseDto(order));
    }

    @Override
    public ResponseEntity<OrderResponseDTO> getOrderDetail(final UUID id) {
        final var order = this.getOrderDetailUseCase.getOrderDetail(id);
        return ResponseEntity.ok(this.orderMapper.asOrderResponseDto(order));
    }

    @Override
    public ResponseEntity<List<OrderListItemDTO>> getOrderList() {
        final List<Order> orders = this.getOrderListUseCase.getOrderList();
        return ResponseEntity.ok(this.orderMapper.asOrderListItemDtos(orders));
    }

    @Override
    public ResponseEntity<OrderResponseDTO> payOrder(final UUID id) {
        final Order order = this.payOrderUseCase.payOrder(id);
        return ResponseEntity.ok(this.orderMapper.asOrderResponseDto(order));
    }

    @Override
    public ResponseEntity<OrderResponseDTO> cancelOrder(final UUID id) {
        final Order order = this.cancelOrderUseCase.cancelOrder(id);
        return ResponseEntity.ok(this.orderMapper.asOrderResponseDto(order));
    }
}
