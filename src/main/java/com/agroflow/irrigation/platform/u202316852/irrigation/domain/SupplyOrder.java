package com.agroflow.irrigation.platform.u202316852.irrigation.domain;

import com.agroflow.irrigation.platform.u202316852.shared.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u202316852.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import java.time.LocalDateTime;
import java.time.ZoneId;
import lombok.Getter;

@Getter
public class SupplyOrder extends AbstractDomainAggregateRoot<SupplyOrder> {
    private final Long id;
    private final Long stationId;
    private final String farmCode;
    private final WaterVolume requestedVolume;
    private final LocalDateTime requestedAt;
    private final OrderStatus orderStatus = OrderStatus.PENDING;

    public SupplyOrder(Long id, Long stationId, String farmCode, WaterVolume volume, LocalDateTime requestedAt) {
        if (stationId == null || stationId <= 0 || farmCode == null || !farmCode.matches("[A-Z]{3}[0-9]{3}")
                || volume == null || volume.amount().signum() <= 0 || requestedAt == null
                || requestedAt.isAfter(LocalDateTime.now(ZoneId.of("America/Lima")))) {
            throw new ReservationFailure(ReservationFailure.Reason.INVALID);
        }
        this.id = id;
        this.stationId = stationId;
        this.farmCode = farmCode;
        this.requestedVolume = volume;
        this.requestedAt = requestedAt;
    }
}
