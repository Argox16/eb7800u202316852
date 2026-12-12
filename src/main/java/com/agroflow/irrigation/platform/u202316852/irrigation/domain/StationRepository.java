package com.agroflow.irrigation.platform.u202316852.irrigation.domain;

import java.util.List;
import java.util.Optional;

public interface StationRepository {
    record Snapshot(WaterStation station, Long revision) {}
    List<WaterStation> findAll();
    Optional<Snapshot> load(Long id);
    void update(Snapshot original);
    void seedIfEmpty(List<WaterStation> stations);
}
