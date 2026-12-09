package com.nertom.tiendamoviles.domain.repository;

/**
 * PUERTO SALIDA - obtiene el prefijo del id según la marca
 */
public interface BrandPrefixPort {
    /**
     * @param brand marca del teléfono (ej.Samsung)
     * @return el prefijo (ej.SMG)
     */
    String findPrefixByBrand(String brand);
}
