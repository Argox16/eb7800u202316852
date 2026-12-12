package com.agroflow.irrigation.platform.u202316852.irrigation.infrastructure.persistence;

import com.agroflow.irrigation.platform.u202316852.irrigation.domain.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class OrderAdapter implements OrderRepository {
    private final SupplyOrderJpaRepository rows;

    public SupplyOrder save(SupplyOrder order) {
        var row = new SupplyOrderEntity();
        row.stationId = order.getStationId();
        row.farmCode = order.getFarmCode();
        row.amount = order.getRequestedVolume().amount();
        row.unit = order.getRequestedVolume().unit();
        row.requestedAt = order.getRequestedAt();
        row.orderStatus = order.getOrderStatus();
        var saved = rows.saveAndFlush(row);
        return new SupplyOrder(saved.getId(), row.stationId, row.farmCode,
                order.getRequestedVolume(), row.requestedAt);

    }


}
