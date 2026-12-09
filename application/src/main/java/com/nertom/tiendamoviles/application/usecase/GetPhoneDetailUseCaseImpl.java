package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.exception.PhoneNotFoundException;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.GetPhoneDetailUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - obitne un teléfono por id desde el repositorio
 */
public class GetPhoneDetailUseCaseImpl implements GetPhoneDetailUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(GetPhoneDetailUseCaseImpl.class);

    private final PhoneRepositoryPort phoneRepositoryPort;

    public GetPhoneDetailUseCaseImpl(final PhoneRepositoryPort phoneRepositoryPort) {
        this.phoneRepositoryPort = phoneRepositoryPort;
    }

    @Override
    public Phone getPhoneDetail(final String id) {
        LOG.debug("Get phone detail, id {}", id);
        final var phone = this.phoneRepositoryPort.findById(id);
        if (phone == null) {
            throw new PhoneNotFoundException(id);
        }
        return phone;
    }
}
