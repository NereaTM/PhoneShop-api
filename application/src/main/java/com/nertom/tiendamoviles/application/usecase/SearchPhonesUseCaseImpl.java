package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.PageResult;
import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.SearchPhonesUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - busca teléfonos por nombre/marca (desde el repositorio)
 */
public class SearchPhonesUseCaseImpl implements SearchPhonesUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(SearchPhonesUseCaseImpl.class);

    private final PhoneRepositoryPort phoneRepositoryPort;

    public SearchPhonesUseCaseImpl(final PhoneRepositoryPort phoneRepositoryPort) {
        this.phoneRepositoryPort = phoneRepositoryPort;
    }

    @Override
    public PageResult<Phone> searchPhones(final String search, final int page, final int size) {
        LOG.debug("Search phone, search {} page {} size {}", search, page, size);
        return this.phoneRepositoryPort.search(search, page, size);
    }
}
