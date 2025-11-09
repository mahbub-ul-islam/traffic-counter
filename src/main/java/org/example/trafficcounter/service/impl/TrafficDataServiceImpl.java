package org.example.trafficcounter.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.trafficcounter.exception.errors.resource.DataNotFoundException;
import org.example.trafficcounter.model.Traffic;
import org.example.trafficcounter.repository.TrafficRepository;
import org.example.trafficcounter.service.TrafficDataService;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficDataServiceImpl
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TrafficDataServiceImpl implements TrafficDataService {

    private final TrafficRepository trafficRepository;

    @Override
    public String getTotalVehicleCount() {
        Long total = trafficRepository.getTotalCarsCount();

        if (total == null || total == 0) {
            throw new DataNotFoundException("No traffic data found");
        }

        String result = "Total cars count: " + total;
        log.info(result);
        return result;
    }

    @Override
    public String getDailyCounts() {
        List<Object[]> results = trafficRepository.getDailyCounts();
        checkDataExists(results, "No daily traffic data found");

        String result = results.stream()
                .map(obj -> obj[0] + " " + obj[1])
                .collect(Collectors.joining("\n"));

        log.info("Daily counts: {} days", results.size());
        return result;
    }

    @Override
    public String getTop3HalfHours() {
        List<Traffic> topTraffic = trafficRepository.findTop3ByOrderByVehicleCountDesc();
        checkDataExists(topTraffic, "No traffic data found for top 3 half hours");

        log.info("Found {} records for top 3 half hours", topTraffic.size());
        return formatTrafficRecords(topTraffic);
    }

    @Override
    public String getLeastCars90MinPeriod() {
        List<Traffic> allRecords = trafficRepository.findAllByIsDeletedFalseOrderByTimestampAsc();

        if (allRecords.size() < 3) {
            throw new DataNotFoundException("Not enough records to find 3 contiguous half-hour periods");
        }

        System.out.println(allRecords.toArray().toString());

        long minSum = Long.MAX_VALUE;
        int minStartIndex = 0;

        for (int i = 0; i <= allRecords.size() - 3; i++) {
            if (areContiguous(allRecords, i, i + 2)) {
                long currentSum = allRecords.get(i).getVehicleCount() +
                        allRecords.get(i + 1).getVehicleCount() +
                        allRecords.get(i + 2).getVehicleCount();

                if (currentSum < minSum) {
                    minSum = currentSum;
                    minStartIndex = i;
                }
            }
        }

        List<Traffic> leastCarsPeriod = allRecords.subList(minStartIndex, minStartIndex + 3);
        log.info("Found least cars 90min period with total {} cars", minSum);
        return formatTrafficRecords(leastCarsPeriod);
    }

    private boolean areContiguous(List<Traffic> records, int start, int end) {
        for (int i = start; i < end; i++) {
            LocalDateTime currentTime = records.get(i).getTimestamp();
            LocalDateTime nextTime = records.get(i + 1).getTimestamp();

            Duration gap = Duration.between(currentTime, nextTime);
            long gapMinutes = gap.toMinutes();

            if (Math.abs(gapMinutes - 30) > 1) {
                return false;
            }
        }
        return true;
    }

    private String formatTrafficRecords(List<Traffic> trafficList) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

        return trafficList.stream()
                .map(traffic -> {
                    String formattedTimestamp = formatter.format(traffic.getTimestamp());
                    return formattedTimestamp + " " + traffic.getVehicleCount();
                })
                .collect(Collectors.joining("\n"));
    }

    private void checkDataExists(List<?> data, String message) {
        if (data == null || data.isEmpty()) {
            throw new DataNotFoundException(message);
        }
    }
}
