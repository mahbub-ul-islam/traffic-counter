package org.example.trafficcounter.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficBatchServiceImplTest
 */
@ExtendWith(MockitoExtension.class)
class TrafficBatchServiceImplTest {

    @Mock
    private JobLauncher jobLauncher;
    @Mock
    private Job trafficJob;
    @Mock
    private JobExecution jobExecution;

    @InjectMocks
    private TrafficBatchServiceImpl trafficBatchService;


    @Test
    void runBatchJob() throws Exception {
        when(jobLauncher.run(eq(trafficJob), any(JobParameters.class))).thenReturn(jobExecution);
        when(jobExecution.getId()).thenReturn(1L);

        trafficBatchService.runBatchJob();

        verify(jobLauncher).run(eq(trafficJob), any(JobParameters.class));
    }
}