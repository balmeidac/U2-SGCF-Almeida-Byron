
package com.uteq.sgcf.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle warehouse not found
    @ExceptionHandler(BodegaNoEncontradaException.class)
    public ResponseEntity<Map<String, String>> manejarNoEncontrada(
            BodegaNoEncontradaException ex) {

        return respuesta(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    // Handle duplicate warehouse code
    @ExceptionHandler(CodigoBodegaDuplicadoException.class)
    public ResponseEntity<Map<String, String>> manejarCodigoDuplicado(
            CodigoBodegaDuplicadoException ex) {

        return respuesta(HttpStatus.CONFLICT, ex.getMessage());
    }

    // Handle duplicate principal warehouse
    @ExceptionHandler(BodegaPrincipalDuplicadaException.class)
    public ResponseEntity<Map<String, String>> manejarPrincipalDuplicada(
            BodegaPrincipalDuplicadaException ex) {

        return respuesta(HttpStatus.CONFLICT, ex.getMessage());
    }

    // Handle validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> manejarValidaciones(
            MethodArgumentNotValidException ex) {

        Map<String, String> errores = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errores.put(error.getField(), error.getDefaultMessage())
        );

        Map<String, Object> cuerpo = new HashMap<>();
        cuerpo.put("mensaje", "Datos inválidos");
        cuerpo.put("errores", errores);

        return ResponseEntity.badRequest().body(cuerpo);
    }

    // Handle malformed JSON
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> manejarJsonInvalido(
            HttpMessageNotReadableException ex) {

        return respuesta(HttpStatus.BAD_REQUEST,
                "El cuerpo JSON es inválido o contiene datos incorrectos.");
    }

    // Generate standardized error response
    private ResponseEntity<Map<String, String>> respuesta(
            HttpStatus estado, String mensaje) {

        Map<String, String> cuerpo = new HashMap<>();
        cuerpo.put("mensaje", mensaje);

        return ResponseEntity.status(estado).body(cuerpo);
    }
}
