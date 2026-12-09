package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.PageResult;
import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.GetPhoneListUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - obtiene el listado paginado de teléfonos desde el repositorio
 */
public class GetPhoneListUseCaseImpl implements GetPhoneListUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(GetPhoneListUseCaseImpl.class);

    private final PhoneRepositoryPort phoneRepositoryPort;

    public GetPhoneListUseCaseImpl(final PhoneRepositoryPort phoneRepositoryPort) {
        this.phoneRepositoryPort = phoneRepositoryPort;
    }

    @Override
    public PageResult<Phone> getPhoneList(final int page, final int size) {
        LOG.debug("Get phone list, page {} size {}", page, size);
        return this.phoneRepositoryPort.findAll(page, size);
    }
}
