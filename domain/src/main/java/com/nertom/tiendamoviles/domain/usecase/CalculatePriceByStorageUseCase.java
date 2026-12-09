package com.nertom.tiendamoviles.domain.usecase;

import java.math.BigDecimal;

/**
 * PUERTO DE ENTRADA - calcula el precio de un teléfono según el almacenamiento elegido
 */
public interface CalculatePriceByStorageUseCase {
    /**
     * @param id identificador del teléfono
     * @param capacity capacidad del teléfono
     * @return devuelve el precio de un teléfono según su capacidad
     */
    BigDecimal calculatePriceByStorage(String id, String capacity);
}
