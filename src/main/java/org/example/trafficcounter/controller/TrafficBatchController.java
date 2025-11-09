package org.example.trafficcounter.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.trafficcounter.service.TrafficBatchService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficBatchController
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/traffic-batch")
@RequiredArgsConstructor
@Tag(name = "Traffic Batch API")
public class TrafficBatchController {

    private final TrafficBatchService trafficBatchService;

    @PostMapping("/run")
    public ResponseEntity<String> startTrafficJob() throws Exception {
        trafficBatchService.runBatchJob();
        return ResponseEntity.status(HttpStatus.OK).body("Batch job completed.");
    }
}
