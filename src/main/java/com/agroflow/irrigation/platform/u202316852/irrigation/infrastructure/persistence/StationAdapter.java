package com.agroflow.irrigation.platform.u202316852.irrigation.infrastructure.persistence;

import com.agroflow.irrigation.platform.u202316852.irrigation.domain.*;
import com.agroflow.irrigation.platform.u202316852.shared.domain.model.valueobjects.WaterVolume;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.Objects;

@Repository
@RequiredArgsConstructor
public class StationAdapter implements StationRepository {
    private final WaterStationJpaRepository rows;

    private WaterStation fromRow(WaterStationEntity row) {
        return new WaterStation(row.getId(), row.stationCode, row.locationCode,
                new WaterVolume(row.amount, row.unit), row.activeOrderId);
    }

    public List<WaterStation> findAll() {
        return rows.findAll().stream().map(this::fromRow).toList();
    }

    public Optional<Snapshot> load(Long id) {
        return rows.findById(id).map(row -> new Snapshot(fromRow(row), row.version));
    }

    public void update(Snapshot original) {
        var station = original.station();
        var row = rows.findById(station.getId()).orElseThrow(
                () -> new ReservationFailure(ReservationFailure.Reason.MISSING));
        if (!Objects.equals(original.revision(), row.version)) {
            throw new ReservationFailure(ReservationFailure.Reason.BUSY);
        }
        row.amount = station.getAvailableVolume().amount();
        row.activeOrderId = station.getActiveOrderId();
        rows.saveAndFlush(row);
    }

    public void seedIfEmpty(List<WaterStation> stations) {
        if (rows.count() != 0) return;
        rows.saveAll(stations.stream().map(station -> {
            var row = new WaterStationEntity();
            row.stationCode = station.getStationCode();
            row.locationCode = station.getLocationCode();
            row.amount = station.getAvailableVolume().amount();
            row.unit = station.getAvailableVolume().unit();
            return row;
        }).toList());
    }
}
