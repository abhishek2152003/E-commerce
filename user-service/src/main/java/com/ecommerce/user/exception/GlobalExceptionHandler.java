package com.ecommerce.user.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourcesAlreadyExistException.class)
    public ResponseEntity<Map<String, Object>> handleExist(ResourcesAlreadyExistException ex){
        Map<String, Object> m = Map.of("error","Conflict","Message",ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(m);
    }
    @ExceptionHandler(ResourcesNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(ResourcesNotFoundException ex){
        Map<String, Object> m = Map.of("error","Not Found","Message",ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(m);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex){
        Map<String, Object> error = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err ->error.put(err.getField(),err.getDefaultMessage()));
        Map<String, Object> body = Map.of("error","Validation Fail","details",error);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleAll(Exception ex){
        Map<String, Object> m = Map.of("error","InternalServer Error","Message",ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(m);
    }
}
