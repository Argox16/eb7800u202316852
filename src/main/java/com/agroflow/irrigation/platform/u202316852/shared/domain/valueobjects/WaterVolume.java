package com.agroflow.irrigation.platform.u202316852.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;


public record WaterVolume(BigDecimal amount, String unit) {
    public WaterVolume {

        if (amount == null || amount.signum() < 0.00 || !("M3".equals(unit) || "L".equals(unit))) {
            throw new IllegalArgumentException("Invalid water volume");
        }
        try {
            amount = amount.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException ex) {
            throw new IllegalArgumentException("Invalid decimal scale", ex);
        }
        if (amount.precision() > 15) throw new IllegalArgumentException("Volume exceeds capacity");
    }


    public WaterVolume subtract(WaterVolume other) {
        if (other == null || !unit.equals(other.unit)) throw new IllegalArgumentException("Unit mismatch");
        return new WaterVolume(amount.subtract(other.amount), unit);
    }
}
