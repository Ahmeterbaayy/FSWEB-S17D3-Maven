package com.workintech.zoo.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Slf4j
@ControllerAdvice
public class ZooGlobalExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<ZooErrorResponse> handleException(ZooException exc) {
        log.error("ZooException occurred: ", exc);

        ZooErrorResponse error = new ZooErrorResponse();
        error.setMessage(exc.getMessage());
        error.setStatus(exc.getHttpStatus().value());
        error.setTimestamp(System.currentTimeMillis());

        return new ResponseEntity<>(error, exc.getHttpStatus());
    }

    @ExceptionHandler
    public ResponseEntity<ZooErrorResponse> handleException(Exception exc) {
        log.error("General exception occurred: ", exc);

        ZooErrorResponse error = new ZooErrorResponse();
        error.setMessage("An unexpected error occurred: " + exc.getMessage());
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setTimestamp(System.currentTimeMillis());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
