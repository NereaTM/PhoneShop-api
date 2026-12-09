package com.nertom.tiendamoviles.domain.usecase;

/**
 * PUERTO ENTRADA - elimina un teléfono
 */
public interface DeletePhoneUseCase {

    /**
     * @param id identificador del teléfono
     * @return {@code true} si el teléfono existía y es eliminado
     */
    boolean deletePhone(String id);
}
