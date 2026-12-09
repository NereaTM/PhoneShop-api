package com.nertom.tiendamoviles.infrastructure.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.PageRequest;

@DataJpaTest(properties = "spring.jpa.hibernate.ddl-auto=none")
@DisplayName("Repositorio JPA: búsqueda de teléfonos")
public class PhoneJpaRepositoryTest {

    @Autowired
    private PhoneJpaRepository phoneJpaRepository;

    @Test
    @DisplayName("Filtra por marca")
    void searchPhone_porMarca_ok() {
        final var resultado = this.phoneJpaRepository.searchPhone("samsung", PageRequest.of(0, 20));

        assertThat(resultado.getTotalElements()).isEqualTo(6);
        assertThat(resultado.getContent().get(0).getBrand()).isEqualTo("Samsung");
    }

    @Test
    @DisplayName("Filtra por nombre")
    void searchPhone_porNombre_ok() {
        final var resultado = this.phoneJpaRepository.searchPhone("galaxy S24", PageRequest.of(0, 20));

        assertThat(resultado.getTotalElements()).isEqualTo(1);
        assertThat(resultado.getContent().get(0).getName()).isEqualTo("Galaxy S24 Ultra");
    }

    @Test
    @DisplayName("Filtra sin resultados porque no coincide nada")
    void searchPhone_sinCoincidencias_ok() {
        final var resultado = this.phoneJpaRepository.searchPhone("marca-falsa", PageRequest.of(0, 20));

        assertThat(resultado.getTotalElements()).isZero();
        assertThat(resultado.getContent()).isEmpty();
    }

    @Test
    @DisplayName("Sin filtros devuelve todos los teléfonos")
    void searchPhone_sinFiltros_ok() {
        final var resultado = this.phoneJpaRepository.searchPhone(null, PageRequest.of(0, 20));

        assertThat(resultado.getTotalElements()).isEqualTo(20);
        assertThat(resultado.getContent()).hasSize(20);
    }

    @Test
    @DisplayName("Busca los teléfonos de una marca")
    void findByBrand_existe_ok() {
        final var resultado = this.phoneJpaRepository.findByBrand("Apple");

        assertThat(resultado).hasSize(2);
        assertThat(resultado).allMatch(phone -> phone.getBrand().equals("Apple"));
    }
}
