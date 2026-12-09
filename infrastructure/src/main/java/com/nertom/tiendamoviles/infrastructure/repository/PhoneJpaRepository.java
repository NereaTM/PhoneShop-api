package com.nertom.tiendamoviles.infrastructure.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * ACCESO A TABLA - consulta la tabla de phone, lo implementa Spring Data
 */
public interface PhoneJpaRepository extends JpaRepository<PhoneEntity, String> {
    @Query("""
       SELECT p FROM PhoneEntity p WHERE
       :search IS NULL OR :search = ''
       OR LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%'))
       OR LOWER(p.brand) LIKE LOWER(CONCAT('%', :search, '%'))
    """)
    Page<PhoneEntity> searchPhone(@Param("search") String search, Pageable pageable);

    List<PhoneEntity> findByBrand(String brand);
}
