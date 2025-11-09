package org.example.trafficcounter.batch.config;

import lombok.RequiredArgsConstructor;
import org.example.trafficcounter.batch.processor.TrafficDataProcessor;
import org.example.trafficcounter.batch.reader.TrafficDataReader;
import org.example.trafficcounter.batch.writer.TrafficDataWriter;
import org.example.trafficcounter.model.Traffic;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : BatchConfig
 */

@Configuration
@RequiredArgsConstructor
public class BatchConfig {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;

    private final TrafficDataReader trafficDataReader;
    private final TrafficDataProcessor trafficDataProcessor;
    private final TrafficDataWriter trafficDataWriter;

    @Bean
    public Step trafficStep() {
        return new StepBuilder("trafficStep", jobRepository)
                .<Traffic, Traffic>chunk(30, transactionManager)
                .reader(trafficDataReader)
                .processor(trafficDataProcessor)
                .writer(trafficDataWriter)
                .build();
    }

    @Bean
    public Job trafficJob() {
        return new JobBuilder("trafficJob", jobRepository)
                .start(trafficStep())
                .build();
    }
}
