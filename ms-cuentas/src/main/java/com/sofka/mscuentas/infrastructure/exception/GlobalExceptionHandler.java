package com.sofka.mscuentas.infrastructure.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(NoSuchElementException.class)
  public ResponseEntity<?> notFound(NoSuchElementException ex){
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Error(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
  }
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<?> validation(MethodArgumentNotValidException ex){
    String msg = ex.getBindingResult().getFieldErrors().stream().map(e -> e.getField()+": "+e.getDefaultMessage()).collect(Collectors.joining("; "));
    return ResponseEntity.badRequest().body(new Error(400, msg));
  }
  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<?> bad(IllegalArgumentException ex){
    // Mensaje requerido por Sofka: "Saldo no disponible"
    return ResponseEntity.badRequest().body(new Error(400, ex.getMessage()));
  }
  record Error(int status, String message){}
}
