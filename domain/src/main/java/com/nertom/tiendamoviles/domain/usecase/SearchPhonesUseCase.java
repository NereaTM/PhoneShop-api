package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.PageResult;
import com.nertom.tiendamoviles.domain.entity.Phone;

/**
 * PUERTO ENTRADA - busca teléfonos por nombre y/o marca
 */
public interface SearchPhonesUseCase {
    /**
     * @param search busca por nombre o marca
     * @param page número de página
     * @param size elementos por página
     * @return página de teléfonos que coinciden, con el total de resultados
     */
    PageResult<Phone> searchPhones(String search, int page, int size);
}
