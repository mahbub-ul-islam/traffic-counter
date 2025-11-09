package org.example.trafficcounter.service.impl;

import org.example.trafficcounter.exception.errors.resource.DataNotFoundException;
import org.example.trafficcounter.model.Traffic;
import org.example.trafficcounter.repository.TrafficRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficDataServiceImplTest
 */
@ExtendWith(MockitoExtension.class)
class TrafficDataServiceImplTest {

    @Mock
    private TrafficRepository trafficRepository;

    @InjectMocks
    private TrafficDataServiceImpl trafficDataService;

    @Test
    void getTotalVehicleCount() {
        when(trafficRepository.getTotalCarsCount()).thenReturn(100L);

        String result = trafficDataService.getTotalVehicleCount();

        assertEquals("Total cars count: 100", result);
    }

    @Test
    void getTotalVehicleCountWithNoData() {
        when(trafficRepository.getTotalCarsCount()).thenReturn(0L);

        assertThrows(DataNotFoundException.class, () -> trafficDataService.getTotalVehicleCount());
    }

    @Test
    void getDailyCounts() {
        List<Object[]> results = Arrays.asList(
                new Object[]{"2021-12-01", 50L},
                new Object[]{"2021-12-02", 60L}
        );
        when(trafficRepository.getDailyCounts()).thenReturn(results);

        String result = trafficDataService.getDailyCounts();

        assertEquals("2021-12-01 50\n2021-12-02 60", result);
    }

    @Test
    void getDailyCountsWithNoData() {
        when(trafficRepository.getDailyCounts()).thenReturn(List.of());

        assertThrows(DataNotFoundException.class, () -> trafficDataService.getDailyCounts());
    }

    @Test
    void getTop3HalfHours() {
        List<Traffic> topTraffic = Arrays.asList(
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 8, 0)).vehicleCount(45L).build(),
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 8, 30)).vehicleCount(40L).build(),
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 9, 0)).vehicleCount(35L).build()
        );
        when(trafficRepository.findTop3ByOrderByVehicleCountDesc()).thenReturn(topTraffic);

        String result = trafficDataService.getTop3HalfHours();

        assertEquals("2021-12-01T08:00:00 45\n2021-12-01T08:30:00 40\n2021-12-01T09:00:00 35", result);
    }

    @Test
    void getLeastCars90MinPeriod() {
        List<Traffic> allRecords = Arrays.asList(
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 2, 0)).vehicleCount(5L).build(),
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 2, 30)).vehicleCount(3L).build(),
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 3, 0)).vehicleCount(4L).build(),
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 3, 30)).vehicleCount(10L).build()
        );
        when(trafficRepository.findAllByIsDeletedFalseOrderByTimestampAsc()).thenReturn(allRecords);

        String result = trafficDataService.getLeastCars90MinPeriod();

        assertEquals("2021-12-01T02:00:00 5\n2021-12-01T02:30:00 3\n2021-12-01T03:00:00 4", result);
    }

    @Test
    void getLeastCars90MinPeriodWithNoData() {
        List<Traffic> allRecords = Arrays.asList(
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 2, 0)).vehicleCount(5L).build(),
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 2, 30)).vehicleCount(3L).build()
        );
        when(trafficRepository.findAllByIsDeletedFalseOrderByTimestampAsc()).thenReturn(allRecords);

        assertThrows(DataNotFoundException.class, () -> trafficDataService.getLeastCars90MinPeriod());
    }

    @Test
    void getLeastCars90MinPeriodWithNoContinuousData() {
        List<Traffic> nonContiguousRecords = Arrays.asList(
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 2, 0)).vehicleCount(1L).build(),
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 2, 30)).vehicleCount(2L).build(),
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 4, 0)).vehicleCount(3L).build(), // 90 min gap - not contiguous
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 4, 30)).vehicleCount(4L).build(),
                Traffic.builder().timestamp(LocalDateTime.of(2021, 12, 1, 5, 0)).vehicleCount(5L).build()
        );

        when(trafficRepository.findAllByIsDeletedFalseOrderByTimestampAsc()).thenReturn(nonContiguousRecords);

        String result = trafficDataService.getLeastCars90MinPeriod();

        assertEquals("2021-12-01T04:00:00 3\n2021-12-01T04:30:00 4\n2021-12-01T05:00:00 5", result);
    }
}