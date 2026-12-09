package com.nertom.tiendamoviles.infrastructure.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.nertom.tiendamoviles.domain.entity.ColorOption;
import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.entity.Specs;
import com.nertom.tiendamoviles.domain.entity.StorageOption;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest(properties = "spring.jpa.hibernate.ddl-auto=none")
@Import({JpaPhoneRepositoryAdapter.class, JpaPhoneMapperImpl.class})
@DisplayName("Adaptador de persistencia: teléfonos")
public class JpaPhoneRepositoryAdapterTest {

    @Autowired
    private JpaPhoneRepositoryAdapter adapter;

    @Test
    @DisplayName("findAll devuelve la página pedida con sus metadatos")
    void findAll_paginaYMetadatos_ok() {
        final var resultado = this.adapter.findAll(0, 5);

        assertThat(resultado.getContent()).hasSize(5);
        assertThat(resultado.getPage()).isEqualTo(0);
        assertThat(resultado.getSize()).isEqualTo(5);
        assertThat(resultado.getTotalElements()).isEqualTo(20);
    }

    @Test
    @DisplayName("search devuelve los teléfonos filtrados con su total")
    void search_porNombreYMarca_ok() {
        final var resultado = this.adapter.search("galaxy S24", 0, 20);

        assertThat(resultado.getTotalElements()).isEqualTo(1);
        assertThat(resultado.getContent()).hasSize(1);
        final var phone = resultado.getContent().get(0);
        assertThat(phone.getName()).isEqualTo("Galaxy S24 Ultra");
        assertThat(phone.getBrand()).isEqualTo("Samsung");
    }

    @Test
    @DisplayName("findById devuelve el teléfono completo si existe")
    void findById_existe_ok() {
        final var phone = this.adapter.findById("SMG-S24U");

        assertThat(phone).isNotNull();
        assertThat(phone.getId()).isEqualTo("SMG-S24U");
        assertThat(phone.getName()).isEqualTo("Galaxy S24 Ultra");
        assertThat(phone.getSpecs()).isNotNull();
        assertThat(phone.getStorageOptions()).hasSize(3);
        assertThat(phone.getColorOptions()).hasSize(4);
    }

    @Test
    @DisplayName("findById devuelve null si el teléfono no existe")
    void findById_noExiste_devuelveNull() {
        final var phone = this.adapter.findById("NO-EXISTE");

        assertThat(phone).isNull();
    }

    @Test
    @DisplayName("findById devuelve null si el id es null")
    void findById_idNull_devuelveNull() {
        final var phone = this.adapter.findById(null);

        assertThat(phone).isNull();
    }

    @Test
    @DisplayName("findByBrand devuelve los teléfonos de esa marca")
    void findByBrand_existe_ok() {
        final var resultado = this.adapter.findByBrand("Apple");

        assertThat(resultado).hasSize(2);
        assertThat(resultado).allMatch(phone -> "Apple".equals(phone.getBrand()));
        assertThat(resultado).extracting(phone -> phone.getId()).containsExactlyInAnyOrder("APL-I15PM", "APL-IP13-128");
    }

    @Test
    @DisplayName("createPhone guarda el teléfono")
    void createPhone_noExiste_ok() {
        final var phone = Phone.builder()
                .id("SMG-S25")
                .brand("Samsung")
                .name("Galaxy S25")
                .basePrice(new BigDecimal("899.00"))
                .specs(Specs.builder().battery("4000 mAh").build())
                .colorOptions(List.of(
                        ColorOption.builder().name("Negro").hexCode("#000000").build()))
                .storageOptions(List.of(
                        StorageOption.builder()
                                .capacity("128 GB")
                                .price(new BigDecimal("899.00"))
                                .build(),
                        StorageOption.builder()
                                .capacity("256 GB")
                                .price(new BigDecimal("959.00"))
                                .build()))
                .build();

        final var resultado = this.adapter.createPhone(phone);
        final var creado = this.adapter.findById("SMG-S25");

        assertThat(resultado).isTrue();
        assertThat(creado.getName()).isEqualTo("Galaxy S25");
        assertThat(creado.getSpecs().getBattery()).isEqualTo("4000 mAh");
        assertThat(creado.getColorOptions()).hasSize(1);
        assertThat(creado.getStorageOptions()).hasSize(2);
    }

    @Test
    @DisplayName("createPhone devuelve false si ya existe un teléfono con ese id")
    void createPhone_existe_false() {
        final var phone = Phone.builder().id("SMG-S24U").build();

        assertThat(this.adapter.createPhone(phone)).isFalse();
    }

    @Test
    @DisplayName("updatePhone actualiza todos los datos")
    void updatePhone_existe_ok() {
        final var phone = Phone.builder()
                .id("SMG-S24U")
                .brand("Samsung")
                .name("Galaxy S24 Ultra Editado")
                .basePrice(new BigDecimal("999.00"))
                .specs(Specs.builder().battery("6000 mAh").build())
                .colorOptions(List.of(
                        ColorOption.builder().name("Rojo").hexCode("#FF0000").build()))
                .storageOptions(List.of(StorageOption.builder()
                        .capacity("2 TB")
                        .price(new BigDecimal("1999.00"))
                        .build()))
                .build();

        final var resultado = this.adapter.updatePhone(phone);
        final var actualizado =
                this.adapter.search("Editado", 0, 20).getContent().get(0);

        assertThat(resultado).isTrue();
        assertThat(actualizado.getName()).isEqualTo("Galaxy S24 Ultra Editado");
        assertThat(actualizado.getBasePrice()).isEqualByComparingTo("999.00");
        assertThat(actualizado.getSpecs().getBattery()).isEqualTo("6000 mAh");
        assertThat(actualizado.getColorOptions())
                .extracting(color -> color.getName())
                .containsExactly("Rojo");
        assertThat(actualizado.getStorageOptions())
                .extracting(storage -> storage.getCapacity())
                .containsExactly("2 TB");
    }

    @Test
    @DisplayName("updatePhone actualiza los datos principales y colores+almacenamiento se quedan igual ")
    void updatePhone_mismasVariantes_ok() {
        final var original = this.adapter.findById("SMG-S24U");
        final var phone = Phone.builder()
                .id("SMG-S24U")
                .brand("Samsung")
                .name("Galaxy S24 Ultra Editado")
                .basePrice(new BigDecimal("999.00"))
                .specs(Specs.builder().battery("6000 mAh").build())
                .colorOptions(original.getColorOptions())
                .storageOptions(original.getStorageOptions())
                .build();

        final var resultado = this.adapter.updatePhone(phone);
        final var actualizado = this.adapter.findById("SMG-S24U");

        assertThat(resultado).isTrue();
        assertThat(actualizado.getName()).isEqualTo("Galaxy S24 Ultra Editado");
        assertThat(actualizado.getSpecs().getBattery()).isEqualTo("6000 mAh");
        assertThat(actualizado.getColorOptions()).containsExactlyInAnyOrderElementsOf(original.getColorOptions());
        assertThat(actualizado.getStorageOptions()).containsExactlyInAnyOrderElementsOf(original.getStorageOptions());
    }

    @Test
    @DisplayName("updatePhone devuelve false si el teléfono no existe")
    void updatePhone_noExiste_false() {
        final var phone = Phone.builder().id("NO EXISTE").build();

        assertThat(this.adapter.updatePhone(phone)).isFalse();
    }

    @Test
    @DisplayName("deletePhone elimina el teléfono y sus datos en cascada")
    void deletePhone_existe_ok() {
        final var resultado = this.adapter.deletePhone("SMG-S24U");

        assertThat(resultado).isTrue();
        assertThat(this.adapter.findAll(0, 5).getTotalElements()).isEqualTo(19);
    }

    @Test
    @DisplayName("deletePhone devuelve false si el teléfono no existe")
    void deletePhone_noExiste_false() {
        assertThat(this.adapter.deletePhone("NO EXISTE")).isFalse();
    }
}
