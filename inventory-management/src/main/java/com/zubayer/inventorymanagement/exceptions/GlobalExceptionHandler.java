package com.zubayer.inventorymanagement.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {

        CustomErrorResponse errorResponse = CustomErrorResponse.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .message(e.getBindingResult().getFieldErrors().getFirst().getDefaultMessage())
                .build();

        return ResponseEntity
                .badRequest()
                .body(errorResponse);

    }


    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<?> handleProductNotFoundException(ProductNotFoundException e) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND.value())
                .body(
                        CustomErrorResponse.builder()
                                .status(HttpStatus.NOT_FOUND.value())
                                .message(e.getMessage())
                                .build()
                );

    }

    @ExceptionHandler(InvalidActionException.class)
    public ResponseEntity<?> handleInvalidActionException(InvalidActionException e) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(
                        CustomErrorResponse.builder()
                                .status(HttpStatus.BAD_REQUEST.value())
                                .message(e.getMessage())
                                .build()
                );

    }

}
