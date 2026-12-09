package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.Phone;

/**
 * PUERTO ENTRADA - detalla un teléfono
 */
public interface GetPhoneDetailUseCase {
    /**
     * @param id identificador del teléfono
     * @return el teléfono con sus specs y variantes de color y almacenamiento
     */
    Phone getPhoneDetail(String id);
}
