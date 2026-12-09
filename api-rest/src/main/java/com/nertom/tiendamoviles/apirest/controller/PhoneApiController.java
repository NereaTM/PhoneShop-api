package com.nertom.tiendamoviles.apirest.controller;

import com.nertom.tiendamoviles.apirest.api.PhoneApi;
import com.nertom.tiendamoviles.apirest.dto.*;
import com.nertom.tiendamoviles.apirest.mapper.RestPhoneMapper;
import com.nertom.tiendamoviles.domain.entity.PageResult;
import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.exception.PhoneNotFoundException;
import com.nertom.tiendamoviles.domain.usecase.*;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * ADAPTADOR REST - traduce las peticiones HTTP /phones a los casos de uso
 */
@RestController
public class PhoneApiController implements PhoneApi {

    private final GetPhoneListUseCase getPhoneListUseCase;
    private final SearchPhonesUseCase searchPhonesUseCase;
    private final GetPhoneDetailUseCase getPhoneDetailUseCase;
    private final GetSimilarPhonesUseCase getSimilarPhonesUseCase;
    private final CalculatePriceByStorageUseCase calculatePriceByStorageUseCase;
    private final CreatePhoneUseCase createPhoneUseCase;
    private final UpdatePhoneUseCase updatePhoneUseCase;
    private final DeletePhoneUseCase deletePhoneUseCase;
    private final RestPhoneMapper phoneMapper;

    public PhoneApiController(
            final GetPhoneListUseCase getPhoneListUseCase,
            final SearchPhonesUseCase searchPhonesUseCase,
            final GetPhoneDetailUseCase getPhoneDetailUseCase,
            final GetSimilarPhonesUseCase getSimilarPhonesUseCase,
            final CalculatePriceByStorageUseCase calculatePriceByStorageUseCase,
            final CreatePhoneUseCase createPhoneUseCase,
            final UpdatePhoneUseCase updatePhoneUseCase,
            final DeletePhoneUseCase deletePhoneUseCase,
            final RestPhoneMapper phoneMapper) {
        this.getPhoneListUseCase = getPhoneListUseCase;
        this.searchPhonesUseCase = searchPhonesUseCase;
        this.getPhoneDetailUseCase = getPhoneDetailUseCase;
        this.getSimilarPhonesUseCase = getSimilarPhonesUseCase;
        this.calculatePriceByStorageUseCase = calculatePriceByStorageUseCase;
        this.createPhoneUseCase = createPhoneUseCase;
        this.updatePhoneUseCase = updatePhoneUseCase;
        this.deletePhoneUseCase = deletePhoneUseCase;
        this.phoneMapper = phoneMapper;
    }

    @Override
    public ResponseEntity<PhonePageDTO> getPhoneList(final String search, final Integer page, final Integer size) {

        final boolean sinFiltros = search == null || search.isBlank();

        final PageResult<Phone> phones;
        if (sinFiltros) {
            phones = this.getPhoneListUseCase.getPhoneList(page, size);
        } else {
            phones = this.searchPhonesUseCase.searchPhones(search, page, size);
        }
        return ResponseEntity.ok(this.phoneMapper.asPhonePageDto(phones));
    }

    @Override
    public ResponseEntity<PhoneDetailDTO> getPhoneDetail(final String id) {
        final Phone phone = this.getPhoneDetailUseCase.getPhoneDetail(id);
        final PhoneDetailDTO detail = this.phoneMapper.asPhoneDetailDto(phone);

        final List<Phone> similars = this.getSimilarPhonesUseCase.getSimilarPhones(id);
        detail.setSimilarProducts(this.phoneMapper.asPhoneListItemDtos(similars));
        return ResponseEntity.ok(detail);
    }

    @Override
    public ResponseEntity<List<PhoneListItemDTO>> getSimilarPhones(final String id) {
        final List<Phone> similars = this.getSimilarPhonesUseCase.getSimilarPhones(id);
        return ResponseEntity.ok(this.phoneMapper.asPhoneListItemDtos(similars));
    }

    @Override
    public ResponseEntity<PhonePriceDTO> getPhonePrice(final String id, final String storage) {
        final BigDecimal price = this.calculatePriceByStorageUseCase.calculatePriceByStorage(id, storage);
        return ResponseEntity.ok(new PhonePriceDTO().price(price));
    }

    @Override
    public ResponseEntity<PhoneResponseDTO> createPhone(final PhoneCreateRequestDTO phoneCreateRequestDTO) {
        final Phone phone = this.phoneMapper.asPhone(phoneCreateRequestDTO);
        final String id = this.createPhoneUseCase.createPhone(phone);
        final Phone created = this.getPhoneDetailUseCase.getPhoneDetail(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(this.phoneMapper.asPhoneResponseDto(created));
    }

    @Override
    public ResponseEntity<PhoneResponseDTO> updatePhone(
            final String id, final PhoneUpdateRequestDTO phoneUpdateRequestDTO) {
        final Phone phone = this.phoneMapper.asPhone(id, phoneUpdateRequestDTO);
        if (!this.updatePhoneUseCase.updatePhone(phone)) {
            throw new PhoneNotFoundException(id);
        }
        final Phone updated = this.getPhoneDetailUseCase.getPhoneDetail(id);
        return ResponseEntity.ok(this.phoneMapper.asPhoneResponseDto(updated));
    }

    @Override
    public ResponseEntity<Void> deletePhone(final String id) {
        if (!this.deletePhoneUseCase.deletePhone(id)) {
            throw new PhoneNotFoundException(id);
        }
        return ResponseEntity.noContent().build();
    }
}
