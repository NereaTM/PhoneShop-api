package com.nertom.tiendamoviles.infrastructure.repository;

import com.nertom.tiendamoviles.domain.entity.PageResult;
import com.nertom.tiendamoviles.domain.entity.Phone;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * ADAPTADOR DE SALIDA - implementa PhoneRepositoryPort consultando H2 con Spring Data
 */
@Repository
public class JpaPhoneRepositoryAdapter implements PhoneRepositoryPort {

    private final PhoneJpaRepository phoneJpaRepository;
    private final JpaPhoneMapper phoneMapper;

    public JpaPhoneRepositoryAdapter(final PhoneJpaRepository phoneJpaRepository, final JpaPhoneMapper phoneMapper) {
        this.phoneJpaRepository = phoneJpaRepository;
        this.phoneMapper = phoneMapper;
    }

    @Override
    public PageResult<Phone> findAll(final int page, final int size) {
        // Pide a la BD solo la página indicada
        final var phonePage = this.phoneJpaRepository.findAll(PageRequest.of(page, size));
        return PageResult.<Phone>builder() // Construye la página de phone
                .content(this.phoneMapper.toDomainEntities(phonePage.getContent()))
                .page(phonePage.getNumber())
                .size(phonePage.getSize())
                .totalElements(phonePage.getTotalElements())
                .build(); // crea el objeto
    }

    @Override
    public PageResult<Phone> search(final String search, final int page, final int size) {
        final var phoneSearch = this.phoneJpaRepository.searchPhone(search, PageRequest.of(page, size));
        return PageResult.<Phone>builder()
                .content(this.phoneMapper.toDomainEntities(phoneSearch.getContent()))
                .page(phoneSearch.getNumber())
                .size(phoneSearch.getSize())
                .totalElements(phoneSearch.getTotalElements())
                .build();
    }

    @Override
    public Phone findById(final String id) {
        if (id == null) {
            return null;
        }
        return this.phoneMapper.toDomainEntity(
                this.phoneJpaRepository.findById(id).orElse(null));
    }

    @Override
    public List<Phone> findByBrand(final String brand) {
        return this.phoneMapper.toDomainEntities(this.phoneJpaRepository.findByBrand(brand));
    }

    @Override
    @Transactional
    public boolean createPhone(final Phone phone) {
        if (this.phoneJpaRepository.existsById(phone.getId())) {
            return false;
        }
        final var phoneEntity = this.phoneMapper.toPhoneEntity(phone);
        phoneEntity.getSpecs().setPhone(phoneEntity);
        this.phoneJpaRepository.save(phoneEntity);
        return true;
    }

    @Override
    @Transactional
    public boolean updatePhone(final Phone phone) {
        final var phoneEntity = this.phoneJpaRepository.findById(phone.getId()).orElse(null);
        if (phoneEntity == null) {
            return false;
        }
        this.phoneMapper.updatePhoneEntity(phone, phoneEntity);
        this.phoneMapper.updateSpecsEntity(phone.getSpecs(), phoneEntity.getSpecs());

        phoneEntity.getColorOptions().clear();
        phoneEntity.getColorOptions().addAll(this.phoneMapper.toColorOptionEntities(phone.getColorOptions()));
        phoneEntity.getStorageOptions().clear();
        phoneEntity.getStorageOptions().addAll(this.phoneMapper.toStorageOptionEntities(phone.getStorageOptions()));
        return true;
    }

    @Override
    public boolean deletePhone(final String id) {
        if (!this.phoneJpaRepository.existsById(id)) {
            return false;
        }
        this.phoneJpaRepository.deleteById(id);
        return true;
    }
}
