package com.seidesamuel.livros_api.exceptions;

public class LivroJaExisteException extends RuntimeException {

    public LivroJaExisteException(String mensagem) {
        super(mensagem);
    }
}