package com.nertom.tiendamoviles.infrastructure.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * ACCESO A TABLA - consulta la tabla de marcas, lo implementa Spring Data
 */
public interface BrandJpaRepository extends JpaRepository<BrandEntity, String> {

    Optional<BrandEntity> findByNameIgnoreCase(String name);
}
