package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.DeletePhoneUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - elimina un teléfono por id a través del repositorio
 */
public class DeletePhoneUseCaseImpl implements DeletePhoneUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(DeletePhoneUseCaseImpl.class);

    private final PhoneRepositoryPort phoneRepositoryPort;

    public DeletePhoneUseCaseImpl(final PhoneRepositoryPort phoneRepositoryPort) {
        this.phoneRepositoryPort = phoneRepositoryPort;
    }

    @Override
    public boolean deletePhone(final String id) {
        LOG.debug("Delete phone {}", id);
        return this.phoneRepositoryPort.deletePhone(id);
    }
}
