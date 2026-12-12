package com.agroflow.irrigation.platform.u202316852.irrigation.interfaces.rest.resources;

import com.agroflow.irrigation.platform.u202316852.shared.domain.model.valueobjects.WaterVolume;

public record OrderResource(
        Long id,
        Long stationId,
        String farmCode,
        WaterVolume requestedVolume,
        String requestedAt,
        String orderStatus) {}
