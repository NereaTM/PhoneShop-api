package com.nertom.tiendamoviles.domain.entity;

import lombok.Builder;
import lombok.Value;

/**
 * Value object con una opción de color de un {@link Phone}
 */
@Value
@Builder
public class ColorOption {
    String name;
    String hexCode;
    String imageUrl;
}
