package com.nertom.tiendamoviles.domain.entity;

import static org.junit.jupiter.api.Assertions.*;

import com.nertom.tiendamoviles.domain.exception.ColorOptionNotFoundException;
import com.nertom.tiendamoviles.domain.exception.StorageOptionNotFoundException;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Dominio: precio según almacenamiento")
public class PhoneTest {

    @Test
    @DisplayName("Devuelve el precio base si no se elige almacenamiento")
    void calculatePriceByStorage_sinAlmacenamiento_ok() {
        Phone phone = Phone.builder().id("2").basePrice(new BigDecimal("849")).build();

        BigDecimal resultado = phone.calculatePriceByStorage(null);

        assertEquals(new BigDecimal("849"), resultado);
    }

    @Test
    @DisplayName("Devuelve el precio del almacenamiento elegido")
    void calculatePriceByStorage_existe_ok() {
        StorageOption storage256 = StorageOption.builder()
                .capacity("256 GB")
                .price(new BigDecimal("899"))
                .build();
        Phone phone = Phone.builder()
                .id("2")
                .basePrice(new BigDecimal("849"))
                .storageOptions(List.of(storage256))
                .build();

        BigDecimal resultado = phone.calculatePriceByStorage("256 GB");

        assertEquals(new BigDecimal("899"), resultado);
    }

    @Test
    @DisplayName("Lanza Exception si el almacenamiento no existe")
    void calculatePriceByStorage_noExiste_lanzaExcepcion() {
        StorageOption storage256 = StorageOption.builder()
                .capacity("256 GB")
                .price(new BigDecimal("899"))
                .build();
        Phone phone = Phone.builder()
                .id("2")
                .basePrice(new BigDecimal("849"))
                .storageOptions(List.of(storage256))
                .build();

        assertThrows(StorageOptionNotFoundException.class, () -> phone.calculatePriceByStorage("1 TB"));
    }

    @Test
    @DisplayName("Lanza Exception si el teléfono no tiene variantes")
    void calculatePriceByStorage_sinVariantes_lanzaExcepcion() {
        Phone phone = Phone.builder().id("3").basePrice(new BigDecimal("849")).build();

        assertThrows(StorageOptionNotFoundException.class, () -> phone.calculatePriceByStorage("128 GB"));
    }

    @Test
    @DisplayName("Devuelve el color si existe")
    void findColorOption_existe_ok() {
        ColorOption negro =
                ColorOption.builder().name("Negro").hexCode("#000000").build();
        Phone phone = Phone.builder().id("2").colorOptions(List.of(negro)).build();

        ColorOption resultado = phone.findColorOption("Negro");

        assertSame(negro, resultado);
    }

    @Test
    @DisplayName("Lanza Exception si el color no existe")
    void findColorOption_noExiste_lanzaExcepcion() {
        ColorOption negro = ColorOption.builder().name("Negro").build();
        Phone phone = Phone.builder().id("2").colorOptions(List.of(negro)).build();

        assertThrows(ColorOptionNotFoundException.class, () -> phone.findColorOption("Rosa"));
    }

    @Test
    @DisplayName("Devuelve la memoria si existe")
    void findStorageOption_existe_ok() {
        StorageOption storage256 = StorageOption.builder()
                .capacity("256 GB")
                .price(new BigDecimal("899"))
                .build();
        Phone phone =
                Phone.builder().id("2").storageOptions(List.of(storage256)).build();

        StorageOption resultado = phone.findStorageOption("256 GB");

        assertSame(storage256, resultado);
    }

    @Test
    @DisplayName("Lanza Exception si la memoria no existe")
    void findStorageOption_noExiste_lanzaExcepcion() {
        StorageOption storage256 = StorageOption.builder()
                .capacity("256 GB")
                .price(new BigDecimal("899"))
                .build();
        Phone phone =
                Phone.builder().id("2").storageOptions(List.of(storage256)).build();

        assertThrows(StorageOptionNotFoundException.class, () -> phone.findStorageOption("257 GB"));
    }
}
