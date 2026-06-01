package com.api.correios.application.exception;

public class CepNotFoundException  extends RuntimeException {

    public CepNotFoundException() {
        super("CEP não encontrado.");
    }
}
