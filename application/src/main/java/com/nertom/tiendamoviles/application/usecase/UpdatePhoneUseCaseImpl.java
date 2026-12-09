package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.UpdatePhoneUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - actualiza un teléfono a través del repositorio
 */
public class UpdatePhoneUseCaseImpl implements UpdatePhoneUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(UpdatePhoneUseCaseImpl.class);

    private final PhoneRepositoryPort phoneRepositoryPort;

    public UpdatePhoneUseCaseImpl(final PhoneRepositoryPort phoneRepositoryPort) {
        this.phoneRepositoryPort = phoneRepositoryPort;
    }

    @Override
    public boolean updatePhone(final Phone phone) {
        LOG.debug("Update phone, id {}", phone.getId());
        return this.phoneRepositoryPort.updatePhone(phone);
    }
}
