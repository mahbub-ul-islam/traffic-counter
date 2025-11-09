package org.example.trafficcounter.batch.processor;

import lombok.extern.slf4j.Slf4j;
import org.example.trafficcounter.model.Traffic;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficDataProcessorImpl
 */

@Slf4j
@Component
public class TrafficDataProcessorImpl implements TrafficDataProcessor {

    private static final String BATCH_USER = "batch-process";

    @Override
    public Traffic process(Traffic traffic) throws Exception {
        traffic.setCreatedBy(BATCH_USER);
        traffic.setUpdatedBy(BATCH_USER);
        traffic.setCreatedAt(LocalDateTime.now());
        traffic.setUpdatedAt(LocalDateTime.now());

        return traffic;
    }
}
