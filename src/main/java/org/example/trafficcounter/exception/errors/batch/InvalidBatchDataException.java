package org.example.trafficcounter.exception.errors.batch;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : InvalidBatchDataException
 */

public class InvalidBatchDataException extends BatchProcessingException {
    public InvalidBatchDataException(String message) {
        super(message, "INVALID_BATCH_DATA");
    }
}
