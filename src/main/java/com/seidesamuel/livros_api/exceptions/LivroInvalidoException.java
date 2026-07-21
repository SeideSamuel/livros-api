package com.seidesamuel.livros_api.exceptions;

public class LivroInvalidoException extends RuntimeException {

    public LivroInvalidoException(String mensagem) {
        super(mensagem);
    }
}