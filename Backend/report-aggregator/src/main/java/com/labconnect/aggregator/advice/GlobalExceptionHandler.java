package com.labconnect.aggregator.advice;

import com.labconnect.aggregator.exception.BadRequestException;
import com.labconnect.aggregator.exception.DownstreamServiceException;
import com.labconnect.aggregator.exception.ResourceNotFoundException;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ApiError buildError(
            String message,
            String errorCode,
            HttpStatus status,
            HttpServletRequest request) {

        return ApiError.builder()
                .success(false)
                .message(message)
                .errorCode(errorCode)
                .path(request.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFound(
            ResourceNotFoundException ex,
            HttpServletRequest request) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(buildError(
                        ex.getMessage(),
                        "RESOURCE_NOT_FOUND",
                        HttpStatus.NOT_FOUND,
                        request
                ));
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError> handleBadRequest(
            BadRequestException ex,
            HttpServletRequest request) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildError(
                        ex.getMessage(),
                        "BAD_REQUEST",
                        HttpStatus.BAD_REQUEST,
                        request
                ));
    }

    @ExceptionHandler(DownstreamServiceException.class)
    public ResponseEntity<ApiError> handleDownstreamServiceFailure(
            DownstreamServiceException ex,
            HttpServletRequest request) {

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(buildError(
                        ex.getMessage(),
                        "DOWNSTREAM_SERVICE_UNAVAILABLE",
                        HttpStatus.SERVICE_UNAVAILABLE,
                        request
                ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGenericException(
            Exception ex,
            HttpServletRequest request) {

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(buildError(
                        "An unexpected error occurred",
                        "INTERNAL_SERVER_ERROR",
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        request
                ));
    }
}