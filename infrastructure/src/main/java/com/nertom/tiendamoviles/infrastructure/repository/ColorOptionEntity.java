package com.nertom.tiendamoviles.infrastructure.repository;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * ENTIDAD JPA - filas de la tabla de colores
 */
@Entity
@Table(name = "color_option")
@Getter
@Setter
@NoArgsConstructor
public class ColorOptionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String hexCode;

    @Column
    private String imageUrl;
}
