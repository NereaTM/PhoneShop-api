package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.Phone;

/**
 * PUERTO ENTRADA - crea un teléfono
 */
public interface CreatePhoneUseCase {
    /**
     * @param phone datos del teléfono sin id
     * @return el id (marca+nombre, ej. SMG-GALAXY-S24-ULTRA)
     */
    String createPhone(Phone phone);
}
