package com.nertom.tiendamoviles.infrastructure.repository;

import com.nertom.tiendamoviles.domain.entity.Brand;
import com.nertom.tiendamoviles.domain.repository.BrandRepositoryPort;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * ADAPTADOR DE SALIDA - implementa BrandRepositoryPort consultando H2 con Spring Data
 */
@Repository
public class JpaBrandRepositoryAdapter implements BrandRepositoryPort {

    private final BrandJpaRepository brandJpaRepository;
    private final JpaBrandMapper brandMapper;

    public JpaBrandRepositoryAdapter(final BrandJpaRepository brandJpaRepository, final JpaBrandMapper brandMapper) {
        this.brandJpaRepository = brandJpaRepository;
        this.brandMapper = brandMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Brand> findAll() {
        return this.brandMapper.toDomainEntities(this.brandJpaRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public Brand findByAcronym(final String acronym) {
        if (acronym == null) {
            return null;
        }
        return this.brandMapper.toDomainEntity(
                this.brandJpaRepository.findById(acronym).orElse(null));
    }

    @Override
    @Transactional(readOnly = true)
    public Brand findByNameIgnoreCase(final String name) {
        return this.brandMapper.toDomainEntity(
                this.brandJpaRepository.findByNameIgnoreCase(name).orElse(null));
    }

    @Override
    @Transactional
    public Brand createBrand(final Brand brand) {
        final var saved = this.brandJpaRepository.save(this.brandMapper.toBrandEntity(brand));
        return this.brandMapper.toDomainEntity(saved);
    }
}
