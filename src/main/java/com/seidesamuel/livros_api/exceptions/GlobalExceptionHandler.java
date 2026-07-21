package com.seidesamuel.livros_api.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LivroNaoEncontradoException.class)

    public ResponseEntity<String> tratarLivroNaoEncontrado(LivroNaoEncontradoException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(LivroJaExisteException.class)

    public ResponseEntity<String> tratarLivroJaExiste(LivroJaExisteException ex) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }

    @ExceptionHandler(LivroInvalidoException.class)

    public ResponseEntity<String> tratarLivroInvalido(LivroInvalidoException ex) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}