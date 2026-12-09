package com.nertom.tiendamoviles.domain.usecase;

import com.nertom.tiendamoviles.domain.entity.Order;
import java.util.UUID;

public interface GetOrderDetailUseCase {
    Order getOrderDetail(UUID id);
}
