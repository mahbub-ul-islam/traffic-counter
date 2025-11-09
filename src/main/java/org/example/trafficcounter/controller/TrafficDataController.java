package org.example.trafficcounter.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.trafficcounter.service.TrafficDataService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficDataController
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/traffic-data")
@RequiredArgsConstructor
@Tag(name = "traffic API")
public class TrafficDataController {

    private final TrafficDataService trafficDataService;

    @GetMapping("/total")
    public ResponseEntity<String> getTotalCars() {
        log.info("Getting total cars count");
        String result = trafficDataService.getTotalVehicleCount();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/daily")
    public ResponseEntity<String> getDailyCounts() {
        log.info("Getting daily counts");
        String result = trafficDataService.getDailyCounts();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/top3")
    public ResponseEntity<String> getTop3HalfHours() {
        log.info("Getting top 3 half hours");
        String result = trafficDataService.getTop3HalfHours();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/least-cars-90min")
    public ResponseEntity<String> getLeastCars90MinPeriod() {
        log.info("Getting least cars 90min period");
        String result = trafficDataService.getLeastCars90MinPeriod();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
}
