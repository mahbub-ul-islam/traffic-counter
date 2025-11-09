package org.example.trafficcounter.batch.reader;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.example.trafficcounter.exception.errors.batch.BatchProcessingException;
import org.example.trafficcounter.exception.errors.batch.InvalidBatchDataException;
import org.example.trafficcounter.model.Traffic;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.batch.item.NonTransientResourceException;
import org.springframework.batch.item.ParseException;
import org.springframework.batch.item.UnexpectedInputException;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.FlatFileParseException;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TextFileTrafficDataReader
 */
@Slf4j
@Component
public class TextFileTrafficDataReader implements TrafficDataReader {

    @Value("${traffic.source.path}")
    private String sourcePath;

    private FlatFileItemReader<Traffic> reader;

    @PostConstruct
    public void init() {
        try {
            log.info("Initializing TextFileTrafficDataReader for: {}", sourcePath);

            reader = new FlatFileItemReaderBuilder<Traffic>()
                    .name("txtTrafficReader")
                    .resource(new FileSystemResource(sourcePath))
                    .linesToSkip(1)
                    .lineMapper((line, lineNumber) -> {
                        String[] parts = line.split("\\s+");
                        if (parts.length != 2) {
                            throw new InvalidBatchDataException("Invalid line format at line " + lineNumber);
                        }
                        try {
                            return Traffic.builder()
                                    .timestamp(LocalDateTime.parse(parts[0]))
                                    .vehicleCount(Long.parseLong(parts[1]))
                                    .build();
                        } catch (DateTimeParseException | NumberFormatException e) {
                            throw new InvalidBatchDataException("Error parsing line " + lineNumber + ": " + e.getMessage());
                        }
                    })
                    .build();

            log.info("TextFileTrafficDataReader initialized successfully");
        } catch (InvalidBatchDataException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to initialize TextFileTrafficDataReader", e);
            throw new BatchProcessingException("Failed to initialize traffic data reader: " + e.getMessage());
        }
    }

    @Override
    public Traffic read() throws Exception {
        try {
            return reader.read();
        } catch (InvalidBatchDataException e) {
            throw new InvalidBatchDataException(e.getMessage());
        } catch (Exception e) {
            log.error("Error reading traffic data", e);
            throw new BatchProcessingException("Error reading traffic data file: " + e.getMessage());
        }
    }

    @PreDestroy
    public void close() {
        if (reader != null) {
            reader.close();
            log.info("TextFileTrafficDataReader closed");
        }
    }
}
