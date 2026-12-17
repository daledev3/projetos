package com.example.dv.planeja_api.common.exceptions;

public class RegistroNaoEncontradoException extends RuntimeException {

    public RegistroNaoEncontradoException() {
        super("Registro nao encontrado");
    }
}
