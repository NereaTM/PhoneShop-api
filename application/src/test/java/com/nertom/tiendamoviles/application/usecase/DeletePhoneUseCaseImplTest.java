package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Caso de uso: elimina un teléfono")
public class DeletePhoneUseCaseImplTest {

    @Mock
    private PhoneRepositoryPort phoneRepositoryPort;

    @InjectMocks
    private DeletePhoneUseCaseImpl deletePhoneUseCase;

    @Test
    @DisplayName("Elimina el teléfono si existe")
    void deletePhone_existe_ok() {
        when(phoneRepositoryPort.deletePhone("1")).thenReturn(true);

        boolean resultado = deletePhoneUseCase.deletePhone("1");

        assertTrue(resultado);
    }

    @Test
    @DisplayName("Devuelve false si el teléfono no existe")
    void deletePhone_noExiste_false() {
        when(phoneRepositoryPort.deletePhone("1")).thenReturn(false);

        boolean resultado = deletePhoneUseCase.deletePhone("1");

        assertFalse(resultado);
    }
}
