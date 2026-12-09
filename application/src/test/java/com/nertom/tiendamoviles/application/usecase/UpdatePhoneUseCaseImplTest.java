package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class UpdatePhoneUseCaseImplTest {

    @Mock
    private PhoneRepositoryPort phoneRepositoryPort;

    @InjectMocks
    private UpdatePhoneUseCaseImpl updatePhoneUseCase;

    @Test
    @DisplayName("Actualiza el teléfono si existe")
    void updatePhone_existe_ok() {
        Phone phone = Phone.builder().id("1").build();
        when(phoneRepositoryPort.updatePhone(phone)).thenReturn(true);

        boolean resultado = updatePhoneUseCase.updatePhone(phone);

        assertTrue(resultado);
    }

    @Test
    @DisplayName("Devuelve false si el teléfono no existe")
    void updatePhone_noExiste_false() {
        Phone phone = Phone.builder().id("1").build();
        when(phoneRepositoryPort.updatePhone(phone)).thenReturn(false);

        boolean resultado = updatePhoneUseCase.updatePhone(phone);

        assertFalse(resultado);
    }
}
