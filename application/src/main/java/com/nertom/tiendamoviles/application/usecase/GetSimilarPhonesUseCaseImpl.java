package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.exception.PhoneNotFoundException;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.GetSimilarPhonesUseCase;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - obtiene los teléfonos con la misma marca
 */
public class GetSimilarPhonesUseCaseImpl implements GetSimilarPhonesUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(GetSimilarPhonesUseCaseImpl.class);

    private final PhoneRepositoryPort phoneRepositoryPort;

    public GetSimilarPhonesUseCaseImpl(final PhoneRepositoryPort phoneRepositoryPort) {
        this.phoneRepositoryPort = phoneRepositoryPort;
    }

    @Override
    public List<Phone> getSimilarPhones(final String id) {
        LOG.debug("Get similar phones, id {}", id);
        final var phone = this.phoneRepositoryPort.findById(id);
        if (phone == null) {
            throw new PhoneNotFoundException(id);
        }
        final var sameBrand = this.phoneRepositoryPort.findByBrand(phone.getBrand());
        final List<Phone> similars = new ArrayList<>();
        for (final Phone candidate : sameBrand) {
            if (candidate.getId().equals(id)) {
                continue;
            }
            similars.add(candidate);
        }
        return similars;
    }
}
