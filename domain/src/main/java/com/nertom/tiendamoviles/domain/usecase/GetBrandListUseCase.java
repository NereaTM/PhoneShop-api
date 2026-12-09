package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.Brand;
import java.util.List;

/**
 * PUERTO ENTRADA - obtiene el listado de marcas
 */
public interface GetBrandListUseCase {
    /**
     * @return todas las marcas, activas e inactivas
     */
    List<Brand> getBrandList();
}
