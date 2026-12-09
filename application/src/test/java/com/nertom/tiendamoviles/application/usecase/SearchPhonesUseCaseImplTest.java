package com.nertom.tiendamoviles.application.usecase;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nertom.tiendamoviles.domain.entity.PageResult;
import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Caso de uso: buscar teléfonos")
public class SearchPhonesUseCaseImplTest {

    @Mock
    private PhoneRepositoryPort phoneRepositoryPort;

    @InjectMocks
    private SearchPhonesUseCaseImpl searchPhonesUseCase;

    @Test
    @DisplayName("Filtra teléfonos por nombre y marca")
    void searchPhones_pasaFiltros_ok() {
        PageResult<Phone> pagina =
                PageResult.<Phone>builder().content(List.of()).build();
        when(phoneRepositoryPort.search("Galaxy", 0, 20)).thenReturn(pagina);

        PageResult<Phone> resultado = searchPhonesUseCase.searchPhones("Galaxy", 0, 20);

        assertSame(pagina, resultado);
        verify(phoneRepositoryPort).search("Galaxy", 0, 20);
    }
}
