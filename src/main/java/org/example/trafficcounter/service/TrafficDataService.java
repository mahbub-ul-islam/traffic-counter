package org.example.trafficcounter.service;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficDataService
 */

public interface TrafficDataService {

    String getTotalVehicleCount();

    String getDailyCounts();

    String getTop3HalfHours();

    String getLeastCars90MinPeriod();
}
