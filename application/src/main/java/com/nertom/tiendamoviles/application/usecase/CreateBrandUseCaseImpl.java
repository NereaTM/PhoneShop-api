package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.Brand;
import com.nertom.tiendamoviles.domain.exception.BrandAlreadyExistsException;
import com.nertom.tiendamoviles.domain.repository.BrandRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.CreateBrandUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - crea una marca a través del repositorio
 */
public class CreateBrandUseCaseImpl implements CreateBrandUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(CreateBrandUseCaseImpl.class);

    private final BrandRepositoryPort brandRepositoryPort;

    public CreateBrandUseCaseImpl(final BrandRepositoryPort brandRepositoryPort) {
        this.brandRepositoryPort = brandRepositoryPort;
    }

    @Override
    public Brand createBrand(final Brand brand) {
        LOG.debug("Create brand, acronym {} name {}", brand.getAcronym(), brand.getName());
        final String acronym = brand.getAcronym().toUpperCase();
        if (this.brandRepositoryPort.findByAcronym(acronym) != null) {
            throw new BrandAlreadyExistsException(acronym);
        }
        if (this.brandRepositoryPort.findByNameIgnoreCase(brand.getName()) != null) {
            throw new BrandAlreadyExistsException(brand.getName());
        }
        final Brand newBrand = brand.toBuilder().acronym(acronym).active(true).build();
        return this.brandRepositoryPort.createBrand(newBrand);
    }
}
