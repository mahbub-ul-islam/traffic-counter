package org.example.trafficcounter.exception.errors.application;

import org.springframework.http.HttpStatus;

/**
 * Created by  : Mahbub
 * Date        : 11/9/2025
 * Project     : AIPS
 * File        : DatabaseAccessException
 */

public class DatabaseAccessException extends ApplicationException {

    public DatabaseAccessException(String message) {
        super(message, "DB_ACCESS_ERROR");
    }

    public DatabaseAccessException(String message, String details) {
        super(message, "DB_ACCESS_ERROR", HttpStatus.INTERNAL_SERVER_ERROR, details);
    }

}
