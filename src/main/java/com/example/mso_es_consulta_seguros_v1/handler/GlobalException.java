package com.example.mso_es_consulta_seguros_v1.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.example.mso_es_consulta_seguros_v1.dto.Response;
import com.example.mso_es_consulta_seguros_v1.exception.NotFoundException;

@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Response> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Response(
                400, "El identificador ingresado no es valido"
        ));
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Response>handlerNotFoundException(NotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response(
                404, ex.getMessage()
        ));
    }

}
