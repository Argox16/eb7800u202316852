package com.agroflow.irrigation.platform.u202316852.irrigation.infrastructure.persistence;

import jakarta.persistence.*;
import java.math.BigDecimal;
import com.agroflow.irrigation.platform.u202316852.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import java.time.LocalDateTime;
import com.agroflow.irrigation.platform.u202316852.irrigation.domain.OrderStatus;

@Entity
@Table(name = "SupplyOrder")
public class SupplyOrderEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false)
    Long stationId;
    @Column(nullable = false)
    String farmCode;
    @Column(nullable = false)
    LocalDateTime requestedAt;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    OrderStatus orderStatus;
    @Column(nullable = false, precision = 15, scale = 2)
    BigDecimal amount;
    @Column(nullable = false)
    String unit;
}
