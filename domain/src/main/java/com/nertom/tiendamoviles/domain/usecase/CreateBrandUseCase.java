package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.Brand;

/**
 * PUERTO ENTRADA - crea una marca
 */
public interface CreateBrandUseCase {
    /**
     * @param brand nombre y acrónimo de la marca nueva
     * @return la marca guardada
     */
    Brand createBrand(Brand brand);
}
