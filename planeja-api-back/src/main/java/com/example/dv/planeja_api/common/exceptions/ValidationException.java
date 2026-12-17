package com.example.dv.planeja_api.common.exceptions;

import com.example.dv.planeja_api.common.validation.CampoInvalido;

import java.util.List;

public class ValidationException extends RuntimeException {

    List<CampoInvalido> campoInvalidos;

    public ValidationException(List<CampoInvalido> campoInvalido) {
        super("Erro de validação");
        this.campoInvalidos = campoInvalidos;
    }

    public List<CampoInvalido> getCampoInvalidos() {
        return campoInvalidos;
    }
}
