package org.example.trafficcounter.controller;

import org.example.trafficcounter.service.TrafficDataService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficDataControllerTest
 */

@ExtendWith(MockitoExtension.class)
class TrafficDataControllerTest {

    @Mock
    private TrafficDataService trafficDataService;

    @InjectMocks
    private TrafficDataController trafficDataController;

    @Test
    void getTotalCars() {
        String expected = "Total cars count: 100";
        when(trafficDataService.getTotalVehicleCount()).thenReturn(expected);

        ResponseEntity<String> response = trafficDataController.getTotalCars();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(expected, response.getBody());
    }

    @Test
    void getDailyCounts() {
        String expected = "2021-12-01 50\n2021-12-02 60";
        when(trafficDataService.getDailyCounts()).thenReturn(expected);

        ResponseEntity<String> response = trafficDataController.getDailyCounts();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(expected, response.getBody());
    }

    @Test
    void getTop3HalfHours() {
        String expected = "2021-12-01T08:00:00 45\n2021-12-01T08:30:00 40\n2021-12-01T09:00:00 35";
        when(trafficDataService.getTop3HalfHours()).thenReturn(expected);

        ResponseEntity<String> response = trafficDataController.getTop3HalfHours();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(expected, response.getBody());
    }

    @Test
    void getLeastCars90MinPeriod() {
        String expected = "2021-12-01T02:00:00 5\n2021-12-01T02:30:00 3\n2021-12-01T03:00:00 4";
        when(trafficDataService.getLeastCars90MinPeriod()).thenReturn(expected);

        ResponseEntity<String> response = trafficDataController.getLeastCars90MinPeriod();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(expected, response.getBody());
    }
}