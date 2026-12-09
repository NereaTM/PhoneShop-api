package com.nertom.tiendamoviles.config;

import com.nertom.tiendamoviles.application.usecase.*;
import com.nertom.tiendamoviles.domain.repository.BrandRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * CONFIGURACIÓN - Registra los casos de uso como beans, application no usa Spring
 */
@Configuration(proxyBeanMethods = false)
public class UseCaseConfiguration {

    @Bean
    public GetBrandListUseCase getBrandListUseCase(final BrandRepositoryPort brandRepositoryPort) {
        return new GetBrandListUseCaseImpl(brandRepositoryPort);
    }

    @Bean
    public CreateBrandUseCase createBrandUseCase(final BrandRepositoryPort brandRepositoryPort) {
        return new CreateBrandUseCaseImpl(brandRepositoryPort);
    }
}
