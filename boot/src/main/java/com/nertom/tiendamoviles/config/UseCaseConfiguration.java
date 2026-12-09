package com.nertom.tiendamoviles.config;

import com.nertom.tiendamoviles.application.usecase.*;
import com.nertom.tiendamoviles.domain.repository.BrandRepositoryPort;
import com.nertom.tiendamoviles.domain.repository.OrderExpirationSettingsRepositoryPort;
import com.nertom.tiendamoviles.domain.repository.OrderRepositoryPort;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * CONFIGURACIÓN - Registra los casos de uso como beans, application no usa Spring
 */
@Configuration(proxyBeanMethods = false)
public class UseCaseConfiguration {

    @Bean
    public GetPhoneListUseCase getPhoneListUseCase(final PhoneRepositoryPort phoneRepositoryPort) {
        return new GetPhoneListUseCaseImpl(phoneRepositoryPort);
    }

    @Bean
    public SearchPhonesUseCase searchPhonesUseCase(final PhoneRepositoryPort phoneRepositoryPort) {
        return new SearchPhonesUseCaseImpl(phoneRepositoryPort);
    }

    @Bean
    public GetPhoneDetailUseCase getPhoneDetailUseCase(final PhoneRepositoryPort phoneRepositoryPort) {
        return new GetPhoneDetailUseCaseImpl(phoneRepositoryPort);
    }

    @Bean
    public GetSimilarPhonesUseCase getSimilarPhonesUseCase(final PhoneRepositoryPort phoneRepositoryPort) {
        return new GetSimilarPhonesUseCaseImpl(phoneRepositoryPort);
    }

    @Bean
    public CalculatePriceByStorageUseCase calculatePriceByStorageUseCase(
            final PhoneRepositoryPort phoneRepositoryPort) {
        return new CalculatePriceByStorageUseCaseImpl(phoneRepositoryPort);
    }

    @Bean
    public CreatePhoneUseCase createPhoneUseCase(
            final PhoneRepositoryPort phoneRepositoryPort, final BrandRepositoryPort brandRepositoryPort) {
        return new CreatePhoneUseCaseImpl(phoneRepositoryPort, brandRepositoryPort);
    }

    @Bean
    public UpdatePhoneUseCase updatePhoneUseCase(final PhoneRepositoryPort phoneRepositoryPort) {
        return new UpdatePhoneUseCaseImpl(phoneRepositoryPort);
    }

    @Bean
    public DeletePhoneUseCase deletePhoneUseCase(final PhoneRepositoryPort phoneRepositoryPort) {
        return new DeletePhoneUseCaseImpl(phoneRepositoryPort);
    }

    @Bean
    public CreateOrderUseCase createOrderUseCase(
            final PhoneRepositoryPort phoneRepositoryPort, final OrderRepositoryPort orderRepositoryPort) {
        return new CreateOrderUseCaseImpl(phoneRepositoryPort, orderRepositoryPort);
    }

    @Bean
    public GetOrderDetailUseCase getOrderDetailUseCase(final OrderRepositoryPort orderRepositoryPort) {
        return new GetOrderDetailUseCaseImpl(orderRepositoryPort);
    }

    @Bean
    public GetOrderListUseCase getOrderListUseCase(final OrderRepositoryPort orderRepositoryPort) {
        return new GetOrderListUseCaseImpl(orderRepositoryPort);
    }

    @Bean
    public PayOrderUseCase payOrderUseCase(final OrderRepositoryPort orderRepositoryPort) {
        return new PayOrderUseCaseImpl(orderRepositoryPort);
    }

    @Bean
    public CancelOrderUseCase cancelOrderUseCase(final OrderRepositoryPort orderRepositoryPort) {
        return new CancelOrderUseCaseImpl(orderRepositoryPort);
    }

    @Bean
    public CancelExpiredOrdersUseCase cancelExpiredOrdersUseCase(
            final OrderRepositoryPort orderRepositoryPort,
            final OrderExpirationSettingsRepositoryPort settingsRepositoryPort) {
        return new CancelExpiredOrdersUseCaseImpl(orderRepositoryPort, settingsRepositoryPort);
    }

    @Bean
    public GetBrandListUseCase getBrandListUseCase(final BrandRepositoryPort brandRepositoryPort) {
        return new GetBrandListUseCaseImpl(brandRepositoryPort);
    }

    @Bean
    public CreateBrandUseCase createBrandUseCase(final BrandRepositoryPort brandRepositoryPort) {
        return new CreateBrandUseCaseImpl(brandRepositoryPort);
    }

    @Bean
    public GetOrderExpirationSettingsUseCase getOrderExpirationSettingsUseCase(
            final OrderExpirationSettingsRepositoryPort settingsRepositoryPort) {
        return new GetOrderExpirationSettingsUseCaseImpl(settingsRepositoryPort);
    }

    @Bean
    public UpdateOrderExpirationSettingsUseCase updateOrderExpirationSettingsUseCase(
            final OrderExpirationSettingsRepositoryPort settingsRepositoryPort) {
        return new UpdateOrderExpirationSettingsUseCaseImpl(settingsRepositoryPort);
    }
}
