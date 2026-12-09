package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.Brand;
import com.nertom.tiendamoviles.domain.exception.BrandAlreadyExistsException;
import com.nertom.tiendamoviles.domain.repository.BrandRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Caso de uso: crear una marca")
public class CreateBrandUseCaseImplTest {

    @Mock
    private BrandRepositoryPort brandRepositoryPort;

    @InjectMocks
    private CreateBrandUseCaseImpl createBrandUseCase;

    @Test
    @DisplayName("Guarda la marca con el acrónimo en mayúsculas y activa")
    void createBrand_datosValidos_ok() {
        Brand brand = Brand.builder().acronym("nok").name("Nokia").build();
        when(brandRepositoryPort.findByAcronym("NOK")).thenReturn(null);
        when(brandRepositoryPort.findByNameIgnoreCase("Nokia")).thenReturn(null);
        when(brandRepositoryPort.createBrand(any())).thenAnswer(inv -> inv.getArgument(0));

        Brand result = createBrandUseCase.createBrand(brand);

        assertEquals("NOK", result.getAcronym());
        assertEquals(true, result.isActive());
        verify(brandRepositoryPort).createBrand(argThat(b -> "NOK".equals(b.getAcronym()) && b.isActive()));
    }

    @Test
    @DisplayName("Lanza BrandAlreadyExistsException si el acrónimo ya existe")
    void createBrand_acronimoRepetido_excepcion() {
        Brand brand = Brand.builder().acronym("SMG").name("Samsung Nueva").build();
        Brand existing =
                Brand.builder().acronym("SMG").name("Samsung").active(true).build();
        when(brandRepositoryPort.findByAcronym("SMG")).thenReturn(existing);

        assertThrows(BrandAlreadyExistsException.class, () -> createBrandUseCase.createBrand(brand));
        verify(brandRepositoryPort, never()).createBrand(any());
    }

    @Test
    @DisplayName("Lanza BrandAlreadyExistsException si el nombre ya existe")
    void createBrand_nombreRepetido_excepcion() {
        Brand brand = Brand.builder().acronym("SAM").name("samsung").build();
        Brand existing =
                Brand.builder().acronym("SMG").name("Samsung").active(true).build();
        when(brandRepositoryPort.findByAcronym("SAM")).thenReturn(null);
        when(brandRepositoryPort.findByNameIgnoreCase("samsung")).thenReturn(existing);

        assertThrows(BrandAlreadyExistsException.class, () -> createBrandUseCase.createBrand(brand));
        verify(brandRepositoryPort, never()).createBrand(any());
    }
}
