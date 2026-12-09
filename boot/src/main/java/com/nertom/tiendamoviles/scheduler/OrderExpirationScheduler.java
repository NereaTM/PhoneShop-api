package com.nertom.tiendamoviles.scheduler;

import com.nertom.tiendamoviles.domain.usecase.CancelExpiredOrdersUseCase;
import com.nertom.tiendamoviles.domain.usecase.GetOrderExpirationSettingsUseCase;
import java.time.Instant;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;
import org.springframework.stereotype.Component;

/**
 * ADAPTADOR DE ENTRADA - lanza la cancelación de pedidos caducados con una frecuencia editable en caliente
 */
@Component
public class OrderExpirationScheduler implements SchedulingConfigurer {

    private final CancelExpiredOrdersUseCase cancelExpiredOrdersUseCase;

    private final GetOrderExpirationSettingsUseCase getOrderExpirationSettingsUseCase;

    public OrderExpirationScheduler(
            final CancelExpiredOrdersUseCase cancelExpiredOrdersUseCase,
            final GetOrderExpirationSettingsUseCase getOrderExpirationSettingsUseCase) {
        this.cancelExpiredOrdersUseCase = cancelExpiredOrdersUseCase;
        this.getOrderExpirationSettingsUseCase = getOrderExpirationSettingsUseCase;
    }

    @Override
    public void configureTasks(final ScheduledTaskRegistrar taskRegistrar) {
        taskRegistrar.addTriggerTask(() -> this.cancelExpiredOrdersUseCase.cancelExpiredOrders(), triggerContext -> {
            final long seconds =
                    this.getOrderExpirationSettingsUseCase.getSettings().getCheckIntervalSeconds();
            final Instant lastCompletion = triggerContext.lastCompletion();
            final Instant base = lastCompletion == null ? Instant.now() : lastCompletion;
            return base.plusSeconds(seconds);
        });
    }
}
