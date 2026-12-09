package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.Brand;
import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.exception.BrandInactiveException;
import com.nertom.tiendamoviles.domain.exception.BrandNotFoundException;
import com.nertom.tiendamoviles.domain.exception.PhoneAlreadyExistsException;
import com.nertom.tiendamoviles.domain.repository.BrandRepositoryPort;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.CreatePhoneUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - genera el id y crea un teléfono a través del repositorio
 */
public class CreatePhoneUseCaseImpl implements CreatePhoneUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(CreatePhoneUseCaseImpl.class);

    private final PhoneRepositoryPort phoneRepositoryPort;

    private final BrandRepositoryPort brandRepositoryPort;

    public CreatePhoneUseCaseImpl(
            final PhoneRepositoryPort phoneRepositoryPort, final BrandRepositoryPort brandRepositoryPort) {
        this.phoneRepositoryPort = phoneRepositoryPort;
        this.brandRepositoryPort = brandRepositoryPort;
    }

    @Override
    public String createPhone(final Phone phone) {
        LOG.debug("Create phone, brand {} name {}", phone.getBrand(), phone.getName());
        final String acronym = phone.getBrand().toUpperCase();
        final Brand brand = this.brandRepositoryPort.findByAcronym(acronym);
        if (brand == null) {
            throw new BrandNotFoundException(phone.getBrand());
        }
        if (!brand.isActive()) {
            throw new BrandInactiveException(acronym);
        }
        final String id = acronym + "-" + this.nameToId(phone.getName());
        final Phone phoneWithId =
                phone.toBuilder().id(id).brand(brand.getName()).build();
        if (!this.phoneRepositoryPort.createPhone(phoneWithId)) {
            throw new PhoneAlreadyExistsException(id);
        }
        return id;
    }

    private String nameToId(final String name) {
        return name.toUpperCase().replaceAll("[^A-Z0-9 ]", "").trim().replaceAll(" +", "-");
    }
}
