package com.dobasicoaoavancado.clinica_estetica.domain;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

public class Documento {
    private final String valor;

    public Documento(String valor){
        if(valor == null || !valor.matches("\\d{3}\\.\\d{3}\\.\\d{3}\\-\\d{2}")){
            throw new IllegalArgumentException("Documento inválido");
        }
        this.valor = valor;
    }

    private boolean valorValido(String valor){
        return valor  != null && valor.length() >= 11;
    }

    public String getValor() {
        return valor;
    }

}
