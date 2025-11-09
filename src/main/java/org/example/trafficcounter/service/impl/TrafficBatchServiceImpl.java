package org.example.trafficcounter.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.trafficcounter.service.TrafficBatchService;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.stereotype.Service;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficBatchServiceImpl
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TrafficBatchServiceImpl implements TrafficBatchService {

    private final JobLauncher jobLauncher;
    private final Job trafficJob;

    @Override
    public void runBatchJob() throws Exception {
        log.info("Starting traffic data import batch job");

        JobParameters jobParameters = new JobParametersBuilder()
                .addLong("startTime", System.currentTimeMillis())
                .toJobParameters();

        JobExecution jobExecution = jobLauncher.run(trafficJob, jobParameters);

        log.info("Batch job submitted with ID: {}", jobExecution.getId());

    }
}
