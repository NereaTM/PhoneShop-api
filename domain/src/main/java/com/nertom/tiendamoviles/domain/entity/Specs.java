package com.nertom.tiendamoviles.domain.entity;

import lombok.Builder;
import lombok.Value;

/**
 * Value objet con las especificaciones técnicas de un {@link Phone}
 */
@Value
@Builder
public class Specs {
    String screen;
    String resolution;
    String processor;
    String mainCamera;
    String selfieCamera;
    String battery;
    String os;
    String screenRefreshRate;
}
