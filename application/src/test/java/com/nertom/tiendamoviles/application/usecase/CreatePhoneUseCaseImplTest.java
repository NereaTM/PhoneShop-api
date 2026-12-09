package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.Brand;
import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.exception.BrandNotFoundException;
import com.nertom.tiendamoviles.domain.exception.PhoneAlreadyExistsException;
import com.nertom.tiendamoviles.domain.repository.BrandRepositoryPort;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Caso de uso: crear un teléfono")
public class CreatePhoneUseCaseImplTest {

    private static final Brand SAMSUNG =
            Brand.builder().acronym("SMG").name("Samsung").active(true).build();

    @Mock
    private PhoneRepositoryPort phoneRepositoryPort;

    @Mock
    private BrandRepositoryPort brandRepositoryPort;

    @InjectMocks
    private CreatePhoneUseCaseImpl createPhoneUseCase;

    @Test
    @DisplayName("Genera el id acrónimo+nombre y guarda el nombre de la marca")
    void createPhone_marcaValida_ok() {
        Phone phone = Phone.builder().brand("smg").name("Galaxy S24 Ultra").build();
        when(brandRepositoryPort.findByAcronym("SMG")).thenReturn(SAMSUNG);
        when(phoneRepositoryPort.createPhone(any())).thenReturn(true);

        String id = createPhoneUseCase.createPhone(phone);

        assertEquals("SMG-GALAXY-S24-ULTRA", id);
        verify(phoneRepositoryPort)
                .createPhone(argThat(p -> "SMG-GALAXY-S24-ULTRA".equals(p.getId()) && "Samsung".equals(p.getBrand())));
    }

    @Test
    @DisplayName("Lanza BrandNotFoundException si el acrónimo no existe")
    void createPhone_marcaDesconocida_excepcion() {
        Phone phone = Phone.builder().brand("NOK").name("3310").build();
        when(brandRepositoryPort.findByAcronym("NOK")).thenReturn(null);

        assertThrows(BrandNotFoundException.class, () -> createPhoneUseCase.createPhone(phone));
        verifyNoInteractions(phoneRepositoryPort);
    }

    @Test
    @DisplayName("Lanza PhoneAlreadyExistsException si el id ya existe")
    void createPhone_idRepetido_excepcion() {
        Phone phone = Phone.builder().brand("SMG").name("Galaxy S24 Ultra").build();
        when(brandRepositoryPort.findByAcronym("SMG")).thenReturn(SAMSUNG);
        when(phoneRepositoryPort.createPhone(any())).thenReturn(false);

        assertThrows(PhoneAlreadyExistsException.class, () -> createPhoneUseCase.createPhone(phone));
    }
}
