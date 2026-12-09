package com.nertom.tiendamoviles.infrastructure.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.entity.OrderPhone;
import com.nertom.tiendamoviles.domain.entity.OrderStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest(properties = "spring.jpa.hibernate.ddl-auto=none")
@Import({JpaOrderRepositoryAdapter.class, JpaOrderMapperImpl.class})
@DisplayName("Adaptador de persistencia: pedidos")
public class JpaOrderRepositoryAdapterTest {

    private static final LocalDateTime CREATED_AT = LocalDateTime.of(2026, 11, 20, 16, 0);

    @Autowired
    private JpaOrderRepositoryAdapter adapter;

    @Autowired
    private OrderJpaRepository orderJpaRepository;

    @Test
    @DisplayName("createOrder guarda el pedido y devuelve los ids generados")
    void createOrder_ok() {
        final UUID id = UUID.randomUUID();
        final var order = Order.builder()
                .id(id)
                .status(OrderStatus.PENDING_PAYMENT)
                .createdAt(CREATED_AT)
                .items(List.of(
                        OrderPhone.builder()
                                .phoneId("SMG-A35")
                                .name("Galaxy A35 5G")
                                .color("Black")
                                .storage("256 GB")
                                .imageUrl("http://prueba.com/a35-black.webp")
                                .quantity(2)
                                .price(new BigDecimal("100.00"))
                                .build(),
                        OrderPhone.builder()
                                .phoneId("SMG-S23")
                                .name("Galaxy S23")
                                .color("Gold")
                                .storage("512 GB")
                                .imageUrl("http://prueba.com/s23-gold.webp")
                                .quantity(1)
                                .price(new BigDecimal("300.00"))
                                .build()))
                .subtotal(new BigDecimal("500.00"))
                .taxRate(new BigDecimal("0.21"))
                .taxAmount(new BigDecimal("105.00"))
                .total(new BigDecimal("605.00"))
                .build();

        final var resultado = this.adapter.createOrder(order);

        assertThat(resultado.getId()).isEqualTo(id);
        assertThat(resultado.getStatus()).isEqualTo(OrderStatus.PENDING_PAYMENT);
        assertThat(resultado.getCreatedAt()).isEqualTo(CREATED_AT);
        assertThat(resultado.getItems()).hasSize(2);
        assertThat(resultado.getItems()).allMatch(linea -> linea.getId() != null);

        final var guardado = this.orderJpaRepository.findById(id).orElseThrow();
        assertThat(guardado.getItems()).hasSize(2);
        assertThat(guardado.getTotal()).isEqualByComparingTo("605.00");
    }

    @Test
    @DisplayName("findAll lista todos los pedidos")
    void findAll_conPedidos_ok() {
        final UUID id1 = UUID.randomUUID();
        final UUID id2 = UUID.randomUUID();
        this.adapter.createOrder(order(id1));
        this.adapter.createOrder(order(id2));

        final var resultado = this.adapter.findAll();

        assertThat(resultado).extracting(pedido -> pedido.getId()).containsExactlyInAnyOrder(id1, id2);
        assertThat(resultado).allMatch(pedido -> pedido.getItems().size() == 1);
    }

    @Test
    @DisplayName("findAll devuelve una lista vacía si no hay pedidos")
    void findAll_sinPedidos_listaVacia() {
        final var resultado = this.adapter.findAll();

        assertThat(resultado).isEmpty();
    }

    @Test
    @DisplayName("findById devuelve el pedido completo si existe")
    void findById_existe_ok() {
        final UUID id = UUID.randomUUID();
        this.adapter.createOrder(order(id));

        final var resultado = this.adapter.findById(id);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(id);
        assertThat(resultado.getStatus()).isEqualTo(OrderStatus.PENDING_PAYMENT);
        assertThat(resultado.getCreatedAt()).isEqualTo(CREATED_AT);
        assertThat(resultado.getTotal()).isEqualByComparingTo("121.00");

        assertThat(resultado.getItems()).hasSize(1);
        final var linea = resultado.getItems().get(0);
        assertThat(linea.getPhoneId()).isEqualTo("SMG-A35");
        assertThat(linea.getName()).isEqualTo("Galaxy A35 5G");
        assertThat(linea.getImageUrl()).isEqualTo("http://prueba.com/a35-black.webp");
        assertThat(linea.getColor()).isEqualTo("Black");
        assertThat(linea.getStorage()).isEqualTo("256 GB");
        assertThat(linea.getQuantity()).isEqualTo(1);
        assertThat(linea.getPrice()).isEqualByComparingTo("100.00");
    }

    @Test
    @DisplayName("findById devuelve null si el pedido no existe")
    void findById_noExiste_devuelveNull() {
        final var resultado = this.adapter.findById(UUID.randomUUID());

        assertThat(resultado).isNull();
    }

    @Test
    @DisplayName("findById devuelve null si el id es null")
    void findById_idNull_devuelveNull() {
        final var resultado = this.adapter.findById(null);

        assertThat(resultado).isNull();
    }

    @Test
    @DisplayName("updateOrderStatus cambia el estado")
    void updateOrderStatus_existe_ok() {
        final UUID id = UUID.randomUUID();
        this.adapter.createOrder(order(id));

        final var resultado = this.adapter.updateOrderStatus(
                order(id).toBuilder().status(OrderStatus.PAID).build());

        assertThat(resultado.getStatus()).isEqualTo(OrderStatus.PAID);

        final var guardado = this.adapter.findById(id);
        assertThat(guardado.getStatus()).isEqualTo(OrderStatus.PAID);
        assertThat(guardado.getCreatedAt()).isEqualTo(CREATED_AT);
        assertThat(guardado.getTotal()).isEqualByComparingTo("121.00");
        assertThat(guardado.getItems()).hasSize(1);
    }

    @Test
    @DisplayName("updateOrderStatus devuelve null si el pedido no existe")
    void updateOrderStatus_noExiste_devuelveNull() {
        final var resultado = this.adapter.updateOrderStatus(
                order(UUID.randomUUID()).toBuilder().status(OrderStatus.PAID).build());

        assertThat(resultado).isNull();
    }

    @Test
    @DisplayName("findExpiredPendingOrders devuelve solo los pendientes creados")
    void findExpiredPendingOrders_filtraEstadoYFecha_ok() {
        final UUID caducado = UUID.randomUUID();
        final UUID reciente = UUID.randomUUID();
        final UUID pagado = UUID.randomUUID();
        this.adapter.createOrder(order(caducado));
        this.adapter.createOrder(
                order(reciente).toBuilder().createdAt(CREATED_AT.plusHours(2)).build());
        this.adapter.createOrder(
                order(pagado).toBuilder().status(OrderStatus.PAID).build());

        final var resultado = this.adapter.findExpiredPendingOrders(CREATED_AT.plusHours(1));

        assertThat(resultado).extracting(pedido -> pedido.getId()).containsExactly(caducado);
    }

    @Test
    @DisplayName("findExpiredPendingOrders devuelve una lista vacía si no hay caducados")
    void findExpiredPendingOrders_sinCaducados_listaVacia() {
        this.adapter.createOrder(order(UUID.randomUUID()));

        final var resultado = this.adapter.findExpiredPendingOrders(CREATED_AT.minusMinutes(1));

        assertThat(resultado).isEmpty();
    }

    private Order order(final UUID id) {
        return Order.builder()
                .id(id)
                .status(OrderStatus.PENDING_PAYMENT)
                .createdAt(CREATED_AT)
                .items(List.of(OrderPhone.builder()
                        .phoneId("SMG-A35")
                        .name("Galaxy A35 5G")
                        .color("Black")
                        .storage("256 GB")
                        .imageUrl("http://prueba.com/a35-black.webp")
                        .quantity(1)
                        .price(new BigDecimal("100.00"))
                        .build()))
                .subtotal(new BigDecimal("100.00"))
                .taxRate(new BigDecimal("0.21"))
                .taxAmount(new BigDecimal("21.00"))
                .total(new BigDecimal("121.00"))
                .build();
    }
}
