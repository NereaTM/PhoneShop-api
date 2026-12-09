package com.nertom.tiendamoviles.domain.repository;

import com.nertom.tiendamoviles.domain.entity.Brand;
import java.util.List;

/**
 * PUERTO SALIDA - para acceder a las marcas
 */
public interface BrandRepositoryPort {

    /**
     * @return todas las marcas
     */
    List<Brand> findAll();

    /**
     * @param acronym acrónimo de la marca
     * @return la marca si existe, o null si no
     */
    Brand findByAcronym(String acronym);

    /**
     * @param name nombre de la marca
     * @return la marca si existe, o null si no
     */
    Brand findByNameIgnoreCase(String name);

    /**
     * @param brand marca nueva
     * @return la marca guardada
     */
    Brand createBrand(Brand brand);
}
