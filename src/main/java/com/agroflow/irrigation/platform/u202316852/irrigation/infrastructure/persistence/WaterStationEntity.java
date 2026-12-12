package com.agroflow.irrigation.platform.u202316852.irrigation.infrastructure.persistence;

import jakarta.persistence.*;
import java.math.BigDecimal;
import com.agroflow.irrigation.platform.u202316852.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;

@Entity
@Table(name = "WaterStation")
public class WaterStationEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false, unique = true)
    String stationCode;
    @Column(nullable = false)
    String locationCode;
    Long activeOrderId;
    @Version
    Long version;
    @Column(nullable = false, precision = 15, scale = 2)
    BigDecimal amount;
    @Column(nullable = false)
    String unit;
}



