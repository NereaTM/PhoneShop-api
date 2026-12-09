package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.PageResult;
import com.nertom.tiendamoviles.domain.entity.Phone;

/**
 * PUERTO ENTRADA - obtiene el listado de teléfonos
 */
public interface GetPhoneListUseCase {
    /**
     * @param page número de página
     * @param size elementos por página
     * @return página de teléfonos con el total de resultados
     */
    PageResult<Phone> getPhoneList(int page, int size);
}
