package com.agroflow.irrigation.platform.u202316852.irrigation.interfaces.rest.resources;

import com.agroflow.irrigation.platform.u202316852.shared.domain.model.valueobjects.WaterVolume;

public record StationResource(
        Long id,
        String stationCode,
        String locationCode,
        WaterVolume availableVolume,
        Long activeOrderId,
        String stationStatus) {}
