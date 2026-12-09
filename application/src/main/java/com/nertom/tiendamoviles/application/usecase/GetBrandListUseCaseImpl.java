package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.Brand;
import com.nertom.tiendamoviles.domain.repository.BrandRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.GetBrandListUseCase;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - obtiene el listado de marcas desde el repositorio
 */
public class GetBrandListUseCaseImpl implements GetBrandListUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(GetBrandListUseCaseImpl.class);

    private final BrandRepositoryPort brandRepositoryPort;

    public GetBrandListUseCaseImpl(final BrandRepositoryPort brandRepositoryPort) {
        this.brandRepositoryPort = brandRepositoryPort;
    }

    @Override
    public List<Brand> getBrandList() {
        LOG.debug("Get brand list");
        return this.brandRepositoryPort.findAll();
    }
}
