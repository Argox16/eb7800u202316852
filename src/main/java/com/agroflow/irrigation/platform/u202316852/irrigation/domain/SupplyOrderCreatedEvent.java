package com.agroflow.irrigation.platform.u202316852.irrigation.domain;

import com.agroflow.irrigation.platform.u202316852.shared.domain.model.valueobjects.WaterVolume;
import java.time.LocalDateTime;

public record SupplyOrderCreatedEvent(Long stationId, Long orderId, WaterVolume requestedVolume,
                                      LocalDateTime requestedAt) {}
