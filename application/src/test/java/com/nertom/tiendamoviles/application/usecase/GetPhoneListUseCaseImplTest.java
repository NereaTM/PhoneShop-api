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
@DisplayName("Caso de uso: listado de teléfonos")
public class GetPhoneListUseCaseImplTest {

    @Mock
    private PhoneRepositoryPort phoneRepositoryPort;

    @InjectMocks
    private GetPhoneListUseCaseImpl getPhoneListUseCase;

    @Test
    @DisplayName("Devuelve el listado paginado de teléfonos")
    void getPhoneList_devuelvePagina_ok() {
        PageResult<Phone> pagina =
                PageResult.<Phone>builder().content(List.of()).build();
        when(phoneRepositoryPort.findAll(0, 20)).thenReturn(pagina);

        PageResult<Phone> resultado = getPhoneListUseCase.getPhoneList(0, 20);

        assertSame(pagina, resultado);
        verify(phoneRepositoryPort).findAll(0, 20);
    }
}
