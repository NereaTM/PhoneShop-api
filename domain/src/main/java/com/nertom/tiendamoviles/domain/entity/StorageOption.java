package com.nertom.tiendamoviles.domain.entity;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Value;

/**
 * Value object con una opción de almacenamiento de un {@link Phone}
 */
@Value
@Builder
public class StorageOption {
    String capacity;
    BigDecimal price;
}
