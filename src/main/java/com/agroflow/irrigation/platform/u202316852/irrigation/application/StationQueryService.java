package com.agroflow.irrigation.platform.u202316852.irrigation.application;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.agroflow.irrigation.platform.u202316852.irrigation.domain.*;
import java.util.List;


@Service
@RequiredArgsConstructor
public class StationQueryService {
    private final StationRepository stations;

    public List<WaterStation> findAll() {
        return stations.findAll();
    }
}
