
package com.example.carbooking.common.error;

import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<Map<String, Object>> handleApi(ApiException ex) {
        return ResponseEntity.status(ex.status()).body(ex.body());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidBody(
            MethodArgumentNotValidException ex) {

        Map<String, String> fields = new TreeMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fields.putIfAbsent(
                    toSnakeCase(error.getField()),
                    error.getDefaultMessage()
            );
        }

        return handleApi(new ValidationException(fields));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleUnreadable(
            HttpMessageNotReadableException ex) {

        return error(
                HttpStatus.BAD_REQUEST,
                "invalid JSON body or wrong value type"
        );
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex) {

        return error(
                HttpStatus.BAD_REQUEST,
                "invalid value for " + ex.getName()
        );
    }

    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<Map<String, Object>> handleOptimisticLock(
            ObjectOptimisticLockingFailureException ex) {

        return error(
                HttpStatus.CONFLICT,
                "someone else changed this record first, please try again"
        );
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> handleIntegrity(
            DataIntegrityViolationException ex) {

        return error(
                HttpStatus.CONFLICT,
                "this conflicts with existing data"
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleOther(Exception ex) {

        if (ex instanceof ErrorResponse errorResponse) {
            String detail = Objects.requireNonNullElse(
                    errorResponse.getBody().getDetail(),
                    "request failed"
            );

            return error(errorResponse.getStatusCode(), detail);
        }

        log.error("unexpected error", ex);

        return error(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "internal server error"
        );
    }

    private static ResponseEntity<Map<String, Object>> error(
            HttpStatusCode status,
            String message) {

        Map<String, Object> body = Map.of("error", message);

        return ResponseEntity.status(status).body(body);
    }

    private static String toSnakeCase(String field) {
        return field
                .replaceAll("([a-z0-9])([A-Z])", "$1_$2")
                .toLowerCase();
    }
}
