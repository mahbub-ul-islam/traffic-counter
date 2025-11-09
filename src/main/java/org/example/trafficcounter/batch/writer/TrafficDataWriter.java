package org.example.trafficcounter.batch.writer;

import org.example.trafficcounter.model.Traffic;
import org.springframework.batch.item.ItemWriter;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficDataWriter
 */

public interface TrafficDataWriter extends ItemWriter<Traffic> {
}
