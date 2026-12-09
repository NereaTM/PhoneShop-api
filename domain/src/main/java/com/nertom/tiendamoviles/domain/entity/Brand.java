package com.nertom.tiendamoviles.domain.entity;

import lombok.Builder;
import lombok.Value;

/**
 * Marca del catálogo, el acrónimo que la define y su estado
 */
@Value
@Builder(toBuilder = true)
public class Brand {
    String acronym;
    String name;
    boolean active;
}
