package com.nertom.tiendamoviles.infrastructure.repository;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * ENTIDAD JPA - filas de la tabla de almacenamiento
 */
@Entity
@Table(name = "storage_option")
@Getter
@Setter
@NoArgsConstructor
public class StorageOptionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String capacity;

    @Column(nullable = false)
    private BigDecimal price;
}
