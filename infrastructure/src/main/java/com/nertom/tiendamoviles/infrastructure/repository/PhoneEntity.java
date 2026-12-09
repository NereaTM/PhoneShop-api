package com.nertom.tiendamoviles.infrastructure.repository;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * ENTIDAD JPA - filas de la tabla de phone
 */
@Entity
@Table(name = "phone")
@Getter
@Setter
@NoArgsConstructor
public class PhoneEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private String name;

    @Column
    private String description;

    @Column(nullable = false)
    private BigDecimal basePrice;

    @Column
    private BigDecimal rating;

    @Column
    private String imageUrl;

    @OneToOne(mappedBy = "phone", cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    private SpecsEntity specs;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "phone_id", nullable = false, updatable = false)
    private List<StorageOptionEntity> storageOptions;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "phone_id", nullable = false, updatable = false)
    private List<ColorOptionEntity> colorOptions;
}
