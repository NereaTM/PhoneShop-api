package com.nertom.tiendamoviles.apirest.mapper;

import com.nertom.tiendamoviles.apirest.dto.*;
import com.nertom.tiendamoviles.domain.entity.PageResult;
import com.nertom.tiendamoviles.domain.entity.Phone;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MAPPER REST - convierte las entidades del dominio en DTOs
 */
@Mapper
public interface RestPhoneMapper {
    List<PhoneListItemDTO> asPhoneListItemDtos(List<Phone> phones);

    PhonePageDTO asPhonePageDto(PageResult<Phone> phonePage);

    @Mapping(target = "similarProducts", ignore = true)
    PhoneDetailDTO asPhoneDetailDto(Phone phone);

    PhoneResponseDTO asPhoneResponseDto(Phone phone);

    @Mapping(target = "id", ignore = true)
    Phone asPhone(PhoneCreateRequestDTO phoneCreateRequestDTO);

    @Mapping(target = "id", source = "id")
    Phone asPhone(String id, PhoneUpdateRequestDTO phoneUpdateRequestDTO);
}
