package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.exception.PhoneNotFoundException;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.CalculatePriceByStorageUseCase;
import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - calcula el precio de un teléfono según el almacenamiento elegido
 */
public class CalculatePriceByStorageUseCaseImpl implements CalculatePriceByStorageUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(CalculatePriceByStorageUseCaseImpl.class);

    private final PhoneRepositoryPort phoneRepositoryPort;

    public CalculatePriceByStorageUseCaseImpl(final PhoneRepositoryPort phoneRepositoryPort) {
        this.phoneRepositoryPort = phoneRepositoryPort;
    }

    @Override
    public BigDecimal calculatePriceByStorage(final String id, final String capacity) {
        LOG.debug("Calculate price by storage, id {}, capacity {}", id, capacity);
        final Phone phone = this.phoneRepositoryPort.findById(id);
        if (phone == null) {
            throw new PhoneNotFoundException(id);
        }
        return phone.calculatePriceByStorage(capacity);
    }
}
