package com.nertom.tiendamoviles.infrastructure.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.nertom.tiendamoviles.domain.entity.Brand;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest(properties = "spring.jpa.hibernate.ddl-auto=none")
@Import({JpaBrandRepositoryAdapter.class, JpaBrandMapperImpl.class})
@DisplayName("Adaptador de persistencia: marcas")
public class JpaBrandRepositoryAdapterTest {

    @Autowired
    private JpaBrandRepositoryAdapter adapter;

    @Test
    @DisplayName("findAll devuelve las 8 marcas del seed, todas activas")
    void findAll_seed_ok() {
        final var resultado = this.adapter.findAll();

        assertThat(resultado).hasSize(8);
        assertThat(resultado).allMatch(brand -> brand.isActive());
    }

    @Test
    @DisplayName("findByAcronym devuelve la marca si existe")
    void findByAcronym_existe_ok() {
        final var resultado = this.adapter.findByAcronym("SMG");

        assertThat(resultado).isNotNull();
        assertThat(resultado.getName()).isEqualTo("Samsung");
        assertThat(resultado.isActive()).isTrue();
    }

    @Test
    @DisplayName("findByAcronym devuelve null si la marca no existe")
    void findByAcronym_noExiste_devuelveNull() {
        final var resultado = this.adapter.findByAcronym("NOK");

        assertThat(resultado).isNull();
    }

    @Test
    @DisplayName("findByAcronym devuelve null si el acrónimo es null")
    void findByAcronym_acronimoNull_devuelveNull() {
        final var resultado = this.adapter.findByAcronym(null);

        assertThat(resultado).isNull();
    }

    @Test
    @DisplayName("findByNameIgnoreCase encuentra la marca sin importar mayúsculas")
    void findByNameIgnoreCase_otrasMayusculas_ok() {
        final var resultado = this.adapter.findByNameIgnoreCase("sAmSuNg");

        assertThat(resultado).isNotNull();
        assertThat(resultado.getAcronym()).isEqualTo("SMG");
    }

    @Test
    @DisplayName("findByNameIgnoreCase devuelve null si el nombre no existe")
    void findByNameIgnoreCase_noExiste_devuelveNull() {
        final var resultado = this.adapter.findByNameIgnoreCase("Nokia");

        assertThat(resultado).isNull();
    }

    @Test
    @DisplayName("createBrand guarda la marca")
    void createBrand_ok() {
        final var brand =
                Brand.builder().acronym("NOK").name("Nokia").active(true).build();

        final var resultado = this.adapter.createBrand(brand);

        assertThat(resultado.getAcronym()).isEqualTo("NOK");
        assertThat(resultado.getName()).isEqualTo("Nokia");
        assertThat(resultado.isActive()).isTrue();
        // Se puede recuperar y hay 9
        assertThat(this.adapter.findByAcronym("NOK")).isNotNull();
        assertThat(this.adapter.findAll()).hasSize(9);
    }
}
