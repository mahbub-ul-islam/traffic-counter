package org.example.trafficcounter.controller;

import org.example.trafficcounter.service.TrafficBatchService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doNothing;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficBatchControllerTest
 */
@ExtendWith(MockitoExtension.class)
class TrafficBatchControllerTest {

    @Mock
    private TrafficBatchService trafficBatchService;

    @InjectMocks
    private TrafficBatchController trafficBatchController;

    @Test
    void startTrafficJob() throws Exception {
        doNothing().when(trafficBatchService).runBatchJob();

        ResponseEntity<String> response = trafficBatchController.startTrafficJob();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Batch job completed.", response.getBody());
    }
}