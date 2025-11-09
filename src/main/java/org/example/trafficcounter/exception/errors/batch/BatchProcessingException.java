package org.example.trafficcounter.exception.errors.batch;

import org.example.trafficcounter.exception.errors.application.ApplicationException;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : BatchProcessingException
 */

public class BatchProcessingException extends ApplicationException {

    public BatchProcessingException(String message) {
        this(message, "BATCH_PROCESSING_ERROR");
    }

    public BatchProcessingException(String message, String errorCode) {
        super(message, errorCode);
    }
}
