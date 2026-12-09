package com.nertom.tiendamoviles.infrastructure.repository;

import com.nertom.tiendamoviles.domain.entity.ColorOption;
import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.entity.Specs;
import com.nertom.tiendamoviles.domain.entity.StorageOption;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * MAPPER JPA - convierte las filas de phone en entidades del dominio
 */
@Mapper
public interface JpaPhoneMapper {

    List<Phone> toDomainEntities(List<PhoneEntity> phoneEntities);

    List<ColorOptionEntity> toColorOptionEntities(List<ColorOption> colorOptions);

    List<StorageOptionEntity> toStorageOptionEntities(List<StorageOption> storageOptions);

    Phone toDomainEntity(PhoneEntity phoneEntity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "specs", ignore = true)
    @Mapping(target = "storageOptions", ignore = true)
    @Mapping(target = "colorOptions", ignore = true)
    void updatePhoneEntity(Phone phone, @MappingTarget PhoneEntity phoneEntity);

    PhoneEntity toPhoneEntity(Phone phone);

    @Mapping(target = "phoneId", ignore = true)
    @Mapping(target = "phone", ignore = true)
    SpecsEntity toSpecsEntity(Specs specs);

    @Mapping(target = "phoneId", ignore = true)
    @Mapping(target = "phone", ignore = true)
    void updateSpecsEntity(Specs specs, @MappingTarget SpecsEntity specsEntity);

    @Mapping(target = "id", ignore = true)
    ColorOptionEntity toColorOptionEntity(ColorOption colorOption);

    @Mapping(target = "id", ignore = true)
    StorageOptionEntity toStorageOptionEntity(StorageOption storageOption);
}
