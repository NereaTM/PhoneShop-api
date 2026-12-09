package com.nertom.tiendamoviles.apirest.mapper;

import com.nertom.tiendamoviles.apirest.dto.BrandCreateRequestDTO;
import com.nertom.tiendamoviles.apirest.dto.BrandDTO;
import com.nertom.tiendamoviles.domain.entity.Brand;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MAPPER REST - convierte las marcas del dominio en DTOs y al revés
 */
@Mapper
public interface RestBrandMapper {

    BrandDTO toBrandDTO(Brand brand);

    List<BrandDTO> toBrandDTOs(List<Brand> brands);

    @Mapping(target = "active", ignore = true)
    Brand toBrand(BrandCreateRequestDTO brandCreateRequestDTO);
}
