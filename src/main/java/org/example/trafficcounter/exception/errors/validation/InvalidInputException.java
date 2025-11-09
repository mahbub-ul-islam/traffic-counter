package org.example.trafficcounter.exception.errors.validation;


import org.example.trafficcounter.exception.errors.application.ApplicationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Created by  : Mahbub
 * Date        : 11/9/2025
 * Project     : AIPS
 * File        : InvalidInputException
 */

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidInputException extends ApplicationException {

    public InvalidInputException(String message) {
        super(message, "INVALID_INPUT", HttpStatus.BAD_REQUEST);
    }

    public InvalidInputException(String message, String details) {
        super(message, "INVALID_INPUT", HttpStatus.BAD_REQUEST, details);
    }

}
