package com.nertom.tiendamoviles.infrastructure.repository;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * ENTIDAD JPA - filas de la tabla de marcas
 */
@Entity
@Table(name = "brand")
@Getter
@Setter
@NoArgsConstructor
public class BrandEntity {
    @Id
    private String acronym;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private boolean active;
}
