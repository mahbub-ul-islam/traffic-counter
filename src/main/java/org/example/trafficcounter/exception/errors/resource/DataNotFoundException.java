package org.example.trafficcounter.exception.errors.resource;

import org.example.trafficcounter.exception.errors.application.ApplicationException;
import org.springframework.http.HttpStatus;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : DataNotFoundException
 */

public class DataNotFoundException extends ApplicationException {
    public DataNotFoundException(String message) {
        super(message, "DATA_NOT_FOUND", HttpStatus.NOT_FOUND);
    }
}
