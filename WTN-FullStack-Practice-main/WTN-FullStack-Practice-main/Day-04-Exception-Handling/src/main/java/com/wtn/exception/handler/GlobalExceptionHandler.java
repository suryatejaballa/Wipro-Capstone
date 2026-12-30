package com.wtn.exception.handler;

import com.wtn.exception.custom.DuplicateStudentException;
import com.wtn.exception.custom.InvalidMarksException;
import com.wtn.exception.custom.StudentNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.LinkedHashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(StudentNotFoundException ex, HttpServletRequest req) {
        return build(HttpStatus.NOT_FOUND, "Student Not Found", ex.getMessage(), req.getRequestURI(), null);
    }

    @ExceptionHandler(DuplicateStudentException.class)
    public ResponseEntity<ErrorResponse> handleDuplicate(DuplicateStudentException ex, HttpServletRequest req) {
        return build(HttpStatus.CONFLICT, "Duplicate Student", ex.getMessage(), req.getRequestURI(), null);
    }

    @ExceptionHandler(InvalidMarksException.class)
    public ResponseEntity<ErrorResponse> handleInvalidMarks(InvalidMarksException ex, HttpServletRequest req) {
        return build(HttpStatus.BAD_REQUEST, "Invalid Marks", ex.getMessage(), req.getRequestURI(), null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        for (FieldError err : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(err.getField(), err.getDefaultMessage());
        }
        return build(HttpStatus.BAD_REQUEST, "Validation Failed",
                "Input validation failed for one or more fields", req.getRequestURI(), fieldErrors);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(Exception ex, HttpServletRequest req) {
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error",
                ex.getMessage(), req.getRequestURI(), null);
    }

    private ResponseEntity<ErrorResponse> build(HttpStatus status, String error, String message,
                                                String path, Map<String, String> validationErrors) {
        ErrorResponse body = new ErrorResponse(status.value(), error, message, path, validationErrors);
        return ResponseEntity.status(status).body(body);
    }
}
