package org.example.trafficcounter.batch.writer;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManagerFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.trafficcounter.model.Traffic;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.stereotype.Component;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficDataWriterImpl
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class TrafficDataWriterImpl implements TrafficDataWriter {

    private final EntityManagerFactory entityManagerFactory;
    private JpaItemWriter<Traffic> writer;

    @PostConstruct
    public void init() {
        writer = new JpaItemWriter<>();
        writer.setEntityManagerFactory(entityManagerFactory);
        log.info("TrafficDataWriter initialized");
    }

    @Override
    public void write(Chunk<? extends Traffic> chunk) throws Exception {
        log.info("Writing {} traffic records to database", chunk.size());
        writer.write(chunk);
    }
}
