package com.agroflow.irrigation.platform.u202316852.irrigation.domain;

public class ReservationFailure extends RuntimeException {
    public enum Reason { INVALID, MISSING, BUSY, UNIT, INSUFFICIENT, INTERNAL }
    public final Reason reason;

    public ReservationFailure(Reason reason) {
        super(reason.name());
        this.reason = reason;
    }
}
