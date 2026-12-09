package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.entity.StorageOption;
import com.nertom.tiendamoviles.domain.exception.PhoneNotFoundException;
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
@DisplayName("Caso de uso: precio según almacenamiento")
public class CalculatePriceByStorageUseCaseImplTest {

    @Mock
    private PhoneRepositoryPort phoneRepositoryPort;

    @InjectMocks
    private CalculatePriceByStorageUseCaseImpl calculatePriceByStorageUseCase;

    @Test
    @DisplayName("Devuelve el precio del almacenamiento si el teléfono existe")
    void calculatePriceByStorage_existe_ok() {
        // Prepara un teléfono y el repositorio falso lo devuelve
        StorageOption storage256 = StorageOption.builder()
                .capacity("256 GB")
                .price(new BigDecimal("899"))
                .build();
        Phone phone = Phone.builder()
                .id("2")
                .basePrice(new BigDecimal("849"))
                .storageOptions(List.of(storage256))
                .build();
        when(phoneRepositoryPort.findById("2")).thenReturn(phone);

        // Ejecuta el caso de uso
        BigDecimal resultado = calculatePriceByStorageUseCase.calculatePriceByStorage("2", "256 GB");

        // Confirma que devuelve el precio de esa opción
        assertEquals(new BigDecimal("899"), resultado);
    }

    @Test
    @DisplayName("Lanza PhoneNotFoundException si el teléfono no existe")
    void calculatePriceByStorage_noExiste_lanzaExcepcion() {
        // El repositorio falso no encuentra el teléfono
        when(phoneRepositoryPort.findById("999")).thenReturn(null);

        // Confirma que el caso de uso lanza la excepción de dominio
        assertThrows(
                PhoneNotFoundException.class,
                () -> calculatePriceByStorageUseCase.calculatePriceByStorage("999", "256 GB"));
    }
}
