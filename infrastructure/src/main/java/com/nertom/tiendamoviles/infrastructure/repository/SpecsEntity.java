package com.nertom.tiendamoviles.infrastructure.repository;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * ENTIDAD JPA - filas de la tabla de specs
 */
@Entity
@Table(name = "specs")
@Getter
@Setter
@NoArgsConstructor
public class SpecsEntity {
    @Id
    private String phoneId;

    @Column
    private String screen;

    @Column
    private String resolution;

    @Column
    private String processor;

    @Column
    private String mainCamera;

    @Column
    private String selfieCamera;

    @Column
    private String battery;

    @Column
    private String os;

    @Column
    private String screenRefreshRate;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "phone_id")
    private PhoneEntity phone;
}
