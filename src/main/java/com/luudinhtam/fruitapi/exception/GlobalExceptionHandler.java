package com.luudinhtam.fruitapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice // Tell that this place is a place where handle all Exceptions for all Controller
public class GlobalExceptionHandler {

    @ExceptionHandler({MethodArgumentNotValidException.class})
    // When @Valid fail, controller will throw MethodArgumentNotValidException
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>(); // Map will contain errors. "field name" : "error message"
                                                        //                              key    :      value
        ex.getBindingResult().getFieldErrors()
                .forEach(e -> errors.putIfAbsent(e.getField(), e.getDefaultMessage()));
        // .getBindingResult - get validate result when binding object
        // .getFieldErrors - get the list of fields which has errors
        // .forEach - loop for each error
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<Map<String, String>> handleDuplicate(DuplicateResourceException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT) // Status 409 - Conflict
                .body(Map.of("error", ex.getMessage()));
        //Map.of: Create quickly a map with 1 pair key-value
        // ex.getMessage(): get this message    ||||
        //                                      vvvv
        // DuplicateResourceException("Fruit already exists");
    }

}
