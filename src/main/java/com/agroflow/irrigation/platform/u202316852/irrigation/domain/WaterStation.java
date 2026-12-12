package com.agroflow.irrigation.platform.u202316852.irrigation.domain;

import com.agroflow.irrigation.platform.u202316852.shared.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u202316852.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;
import com.agroflow.irrigation.platform.u202316852.irrigation.domain.ReservationFailure.Reason;

@Getter
public class WaterStation extends AbstractDomainAggregateRoot<WaterStation> {
    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private WaterVolume availableVolume;
    private Long activeOrderId;

    public WaterStation(Long id, String stationCode, String locationCode, WaterVolume volume, Long activeOrderId) {
        if (stationCode == null || !stationCode.matches("AF-[0-9]{6}") ||
                locationCode == null || locationCode.isBlank() || volume == null) {
            throw new IllegalArgumentException("Invalid station");
        }
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolume = volume;
        this.activeOrderId = activeOrderId;
    }

    public boolean isEligibleForSupply() {
        return activeOrderId == null && availableVolume.amount().signum() > 0;
    }

    public String stationStatus() {
        return isEligibleForSupply() ? "AVAILABLE" : "UNAVAILABLE";
    }

    public void validateReservation(WaterVolume requested) {
        if (!isEligibleForSupply()) throw new ReservationFailure(Reason.BUSY);
        if (!availableVolume.unit().equals(requested.unit())) throw new ReservationFailure(Reason.UNIT);
        if (requested.amount().compareTo(availableVolume.amount()) > 0) {
            throw new ReservationFailure(Reason.INSUFFICIENT);
        }
    }

    public boolean reserve(Long orderId, WaterVolume requested) {
        if (orderId == null || requested == null || requested.amount().signum() <= 0) {
            throw new ReservationFailure(Reason.INVALID);
        }
        if (orderId.equals(activeOrderId)) return false;
        validateReservation(requested);
        availableVolume = availableVolume.subtract(requested);
        activeOrderId = orderId;
        return true;
    }
}
