package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.CartItem;
import com.nertom.tiendamoviles.domain.entity.ColorOption;
import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.entity.OrderStatus;
import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.entity.StorageOption;
import com.nertom.tiendamoviles.domain.exception.ColorOptionNotFoundException;
import com.nertom.tiendamoviles.domain.exception.PhoneNotFoundException;
import com.nertom.tiendamoviles.domain.repository.OrderRepositoryPort;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Caso de uso: crear pedido")
public class CreateOrderUseCaseImplTest {

    @Mock
    private PhoneRepositoryPort phoneRepositoryPort;

    @Mock
    private OrderRepositoryPort orderRepositoryPort;

    @InjectMocks
    private CreateOrderUseCaseImpl createOrderUseCase;

    @Test
    @DisplayName("Crea el pedido pendiente de pago con precios × cantidad, IVA, total, nombre e imagen")
    void createOrder_itemsValidos_ok() {
        when(phoneRepositoryPort.findById("SMG-A35"))
                .thenReturn(phone(
                        "SMG-A35", "Galaxy A35 5G", "Black", "http://prueba.com/a35-black.webp", "256 GB", "100.00"));
        when(phoneRepositoryPort.findById("SMG-S23"))
                .thenReturn(
                        phone("SMG-S23", "Galaxy S23", "Gold", "http://prueba.com/s23-gold.webp", "512 GB", "300.00"));

        when(orderRepositoryPort.createOrder(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Order resultado = createOrderUseCase.createOrder(
                List.of(item("SMG-A35", "Black", "256 GB", 2), item("SMG-S23", "Gold", "512 GB", 1)));

        assertNotNull(resultado.getId());
        assertEquals(OrderStatus.PENDING_PAYMENT, resultado.getStatus());
        assertNotNull(resultado.getCreatedAt());

        assertEquals(2, resultado.getItems().size());
        assertEquals("Black", resultado.getItems().get(0).getColor());
        assertEquals(2, resultado.getItems().get(0).getQuantity());
        assertEquals(new BigDecimal("100.00"), resultado.getItems().get(0).getPrice());

        assertEquals("Galaxy A35 5G", resultado.getItems().get(0).getName());
        assertEquals(
                "http://prueba.com/a35-black.webp", resultado.getItems().get(0).getImageUrl());
        assertEquals("Galaxy S23", resultado.getItems().get(1).getName());
        assertEquals(
                "http://prueba.com/s23-gold.webp", resultado.getItems().get(1).getImageUrl());

        // 500 + 21% IVA (500+105=605)
        assertEquals(new BigDecimal("500.00"), resultado.getSubtotal());
        assertEquals(new BigDecimal("105.00"), resultado.getTaxAmount());
        assertEquals(new BigDecimal("605.00"), resultado.getTotal());

        verify(orderRepositoryPort).createOrder(any());
    }

    @Test
    @DisplayName("Lanza PhoneNotFoundException si el teléfono no existe")
    void createOrder_telefonoNoExiste_lanzaExcepcion() {
        when(phoneRepositoryPort.findById("999")).thenReturn(null);

        assertThrows(
                PhoneNotFoundException.class,
                () -> createOrderUseCase.createOrder(List.of(item("999", "Black", "256 GB", 1))));
        verify(orderRepositoryPort, never()).createOrder(any());
    }

    @Test
    @DisplayName("Lanza ColorOptionNotFoundException si el color no existe")
    void createOrder_colorNoExiste_lanzaExcepcion() {
        when(phoneRepositoryPort.findById("SMG-A35"))
                .thenReturn(phone("SMG-A35", "Galaxy A35 5G", "Black", null, "256 GB", "100.00"));

        assertThrows(
                ColorOptionNotFoundException.class,
                () -> createOrderUseCase.createOrder(List.of(item("SMG-A35", "Rosa", "256 GB", 1))));
        verify(orderRepositoryPort, never()).createOrder(any());
    }

    private Phone phone(String id, String name, String color, String imageUrl, String capacity, String price) {
        return Phone.builder()
                .id(id)
                .name(name)
                .colorOptions(List.of(
                        ColorOption.builder().name(color).imageUrl(imageUrl).build()))
                .storageOptions(List.of(StorageOption.builder()
                        .capacity(capacity)
                        .price(new BigDecimal(price))
                        .build()))
                .build();
    }

    private CartItem item(String phoneId, String color, String capacity, int quantity) {
        return CartItem.builder()
                .phoneId(phoneId)
                .colorName(color)
                .storageCapacity(capacity)
                .quantity(quantity)
                .build();
    }
}
