package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.exception.PhoneNotFoundException;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Caso de uso: detalle de teléfono")
public class GetPhoneDetailUseCaseImplTest {

    @Mock
    private PhoneRepositoryPort phoneRepositoryPort;

    @InjectMocks
    private GetPhoneDetailUseCaseImpl getPhoneDetailUseCase;

    @Test
    @DisplayName("Devuelve el teléfono si existe")
    void getPhoneDetail_existe_ok() {
        Phone phone = Phone.builder().id("1").build();
        when(phoneRepositoryPort.findById("1")).thenReturn(phone);

        Phone resultado = getPhoneDetailUseCase.getPhoneDetail("1");

        assertSame(phone, resultado);
    }

    @Test
    @DisplayName("Lanza PhoneNotFoundException si no existe")
    void getPhoneDetail_noExiste_lanzaExcepcion() {
        when(phoneRepositoryPort.findById("999")).thenReturn(null);

        assertThrows(PhoneNotFoundException.class, () -> getPhoneDetailUseCase.getPhoneDetail("999"));
    }
}
