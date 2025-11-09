package org.example.trafficcounter.batch.processor;

import org.example.trafficcounter.model.Traffic;
import org.springframework.batch.item.ItemProcessor;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficDataProcessor
 */

public interface TrafficDataProcessor extends ItemProcessor<Traffic, Traffic> {
}
