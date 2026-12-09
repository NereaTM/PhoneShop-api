package com.nertom.tiendamoviles.apirest.controller;

import com.nertom.tiendamoviles.apirest.api.BrandApi;
import com.nertom.tiendamoviles.apirest.dto.BrandCreateRequestDTO;
import com.nertom.tiendamoviles.apirest.dto.BrandDTO;
import com.nertom.tiendamoviles.apirest.mapper.RestBrandMapper;
import com.nertom.tiendamoviles.domain.usecase.CreateBrandUseCase;
import com.nertom.tiendamoviles.domain.usecase.GetBrandListUseCase;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * ADAPTADOR DE ENTRADA - implementa BrandApi generada desde el contrato OpenAPI
 */
@RestController
public class BrandApiController implements BrandApi {

    private final GetBrandListUseCase getBrandListUseCase;
    private final CreateBrandUseCase createBrandUseCase;
    private final RestBrandMapper brandMapper;

    public BrandApiController(
            final GetBrandListUseCase getBrandListUseCase,
            final CreateBrandUseCase createBrandUseCase,
            final RestBrandMapper brandMapper) {
        this.getBrandListUseCase = getBrandListUseCase;
        this.createBrandUseCase = createBrandUseCase;
        this.brandMapper = brandMapper;
    }

    @Override
    public ResponseEntity<List<BrandDTO>> getBrandList() {
        return ResponseEntity.ok(this.brandMapper.toBrandDTOs(this.getBrandListUseCase.getBrandList()));
    }

    @Override
    public ResponseEntity<BrandDTO> createBrand(final BrandCreateRequestDTO brandCreateRequestDTO) {
        final var created = this.createBrandUseCase.createBrand(this.brandMapper.toBrand(brandCreateRequestDTO));
        return ResponseEntity.status(HttpStatus.CREATED).body(this.brandMapper.toBrandDTO(created));
    }
}
