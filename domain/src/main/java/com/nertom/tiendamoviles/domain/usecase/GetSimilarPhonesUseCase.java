package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.Phone;
import java.util.List;

/**
 * PUERTO ENTRADA - lista teléfonos similares a otro concreto
 */
public interface GetSimilarPhonesUseCase {
    /**
     * @param id identificador del teléfono de referencia
     * @return teléfonos similares, sin incluir el de referencia
     */
    List<Phone> getSimilarPhones(String id);
}
