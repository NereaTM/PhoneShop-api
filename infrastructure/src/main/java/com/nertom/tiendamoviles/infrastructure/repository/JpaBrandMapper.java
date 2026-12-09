package com.nertom.tiendamoviles.infrastructure.repository;

import com.nertom.tiendamoviles.domain.entity.Brand;
import java.util.List;
import org.mapstruct.Mapper;

/**
 * MAPPER JPA - convierte las marcas del dominio en filas y al revés
 */
@Mapper
public interface JpaBrandMapper {

    BrandEntity toBrandEntity(Brand brand);

    Brand toDomainEntity(BrandEntity brandEntity);

    List<Brand> toDomainEntities(List<BrandEntity> brandEntities);
}
