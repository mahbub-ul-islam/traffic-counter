package org.example.trafficcounter.batch.reader;

import org.example.trafficcounter.model.Traffic;
import org.springframework.batch.item.ItemReader;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficDataReader
 */

public interface TrafficDataReader extends ItemReader<Traffic> {
}
