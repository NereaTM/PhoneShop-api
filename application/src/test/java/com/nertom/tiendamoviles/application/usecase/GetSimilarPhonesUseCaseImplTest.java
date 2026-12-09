package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.exception.PhoneNotFoundException;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Caso de uso: teléfonos similares")
public class GetSimilarPhonesUseCaseImplTest {

    @Mock
    private PhoneRepositoryPort phoneRepositoryPort;

    @InjectMocks
    private GetSimilarPhonesUseCaseImpl getSimilarPhonesUseCase;

    @Test
    @DisplayName("Devuelve los de la misma marca sin incluir el propio teléfono")
    void getSimilarPhones_mismaMarca_sinElPropio_ok() {
        Phone iphone12 = Phone.builder().id("1").brand("Apple").build();
        Phone iphone13 = Phone.builder().id("3").brand("Apple").build();

        when(phoneRepositoryPort.findById("1")).thenReturn(iphone12);
        when(phoneRepositoryPort.findByBrand("Apple")).thenReturn(List.of(iphone12, iphone13));

        List<Phone> resultado = getSimilarPhonesUseCase.getSimilarPhones("1");

        assertEquals(List.of(iphone13), resultado);
    }

    @Test
    @DisplayName("Lanza PhoneNotFoundException si el teléfono no existe")
    void getSimilarPhones_noExiste_lanzaExcepcion() {
        when(phoneRepositoryPort.findById("999")).thenReturn(null);

        assertThrows(PhoneNotFoundException.class, () -> getSimilarPhonesUseCase.getSimilarPhones("999"));
    }
}
