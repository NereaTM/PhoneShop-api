package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.Phone;

/**
 * PUERTO ENTRADA - actualiza un teléfono
 */
public interface UpdatePhoneUseCase {
    /**
     * @param phone teléfono con su id, datos básicos + specs
     * @return el teléfono se ha actualizado
     */
    boolean updatePhone(Phone phone);
}
