package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.Brand;
import com.nertom.tiendamoviles.domain.repository.BrandRepositoryPort;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Caso de uso: listado de marcas")
public class GetBrandListUseCaseImplTest {

    @Mock
    private BrandRepositoryPort brandRepositoryPort;

    @InjectMocks
    private GetBrandListUseCaseImpl getBrandListUseCase;

    @Test
    @DisplayName("Devuelve todas las marcas")
    void getBrandList_conMarcas_todas() {
        Brand samsung =
                Brand.builder().acronym("SMG").name("Samsung").active(true).build();
        Brand nokia = Brand.builder().acronym("NOK").name("Nokia").active(false).build();
        when(brandRepositoryPort.findAll()).thenReturn(List.of(samsung, nokia));

        List<Brand> result = getBrandListUseCase.getBrandList();

        assertEquals(List.of(samsung, nokia), result);
    }

    @Test
    @DisplayName("Devuelve una lista vacía si no hay marcas")
    void getBrandList_sinMarcas_vacia() {
        when(brandRepositoryPort.findAll()).thenReturn(List.of());

        List<Brand> result = getBrandListUseCase.getBrandList();

        assertTrue(result.isEmpty());
    }
}
