package com.nertom.tiendamoviles.application.usecase;

import com.nertom.tiendamoviles.domain.entity.CartItem;
import com.nertom.tiendamoviles.domain.entity.Order;
import com.nertom.tiendamoviles.domain.entity.OrderPhone;
import com.nertom.tiendamoviles.domain.exception.PhoneNotFoundException;
import com.nertom.tiendamoviles.domain.repository.OrderRepositoryPort;
import com.nertom.tiendamoviles.domain.repository.PhoneRepositoryPort;
import com.nertom.tiendamoviles.domain.usecase.CreateOrderUseCase;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CASO DE USO - valída los teléfonos, calcula los precios y guarda el pedido pendiente de pago
 */
public class CreateOrderUseCaseImpl implements CreateOrderUseCase {

    private static final Logger LOG = LoggerFactory.getLogger(CreateOrderUseCaseImpl.class);

    private final PhoneRepositoryPort phoneRepositoryPort;
    private final OrderRepositoryPort orderRepositoryPort;

    public CreateOrderUseCaseImpl(
            final PhoneRepositoryPort phoneRepositoryPort, final OrderRepositoryPort orderRepositoryPort) {
        this.phoneRepositoryPort = phoneRepositoryPort;
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public Order createOrder(final List<CartItem> items) {
        LOG.debug("Create order, {} items", items.size());

        final List<OrderPhone> orderPhones = new ArrayList<>();

        for (final CartItem item : items) {
            final var phone = this.phoneRepositoryPort.findById(item.getPhoneId());
            if (phone == null) {
                throw new PhoneNotFoundException(item.getPhoneId());
            }

            final var colorOption = phone.findColorOption(item.getColorName());
            final var storageOption = phone.findStorageOption(item.getStorageCapacity());

            final OrderPhone orderPhone = OrderPhone.builder()
                    .phoneId(phone.getId())
                    .name(phone.getName())
                    .imageUrl(colorOption.getImageUrl())
                    .color(colorOption.getName())
                    .storage(storageOption.getCapacity())
                    .quantity(item.getQuantity())
                    .price(storageOption.getPrice())
                    .build();
            orderPhones.add(orderPhone);
        }

        return this.orderRepositoryPort.createOrder(Order.create(orderPhones));
    }
}
