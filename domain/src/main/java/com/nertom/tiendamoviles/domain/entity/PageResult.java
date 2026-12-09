package com.nertom.tiendamoviles.domain.entity;

import java.util.List;
import lombok.Builder;
import lombok.Value;

/**
 * Para paginar en el dominio sin meter Spring Data
 * @param <T> Tipo de los elementos de la página
 */
@Value
@Builder
public class PageResult<T> {
    List<T> content;
    int page;
    int size;
    long totalElements;
}
