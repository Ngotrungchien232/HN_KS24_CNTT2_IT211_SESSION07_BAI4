package com.session07_bai4.exception;

import com.session07_bai4.dto.ErrorResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Bat loi tu tat ca Controller, tra ve JSON chuan
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Xu ly ResourceNotFoundException -> 404
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(
            ResourceNotFoundException ex) {

        System.out.println("HANDLER: Bat duoc ResourceNotFoundException");
        System.out.println("HANDLER: Chuan bi tra JSON loi ve cho client");

        // Tao JSON loi chuan - KHONG lo stack trace
        ErrorResponse error = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // Xu ly cac loi chung khac -> 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {

        System.out.println("HANDLER: Bat duoc loi khong xac dinh");

        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "He thong dang gap su co. Vui long thu lai sau."
                // KHONG tra ex.getMessage() de tranh lo thong tin noi bo
        );

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
