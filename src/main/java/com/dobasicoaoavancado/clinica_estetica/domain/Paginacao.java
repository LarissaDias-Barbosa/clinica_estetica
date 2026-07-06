package com.dobasicoaoavancado.clinica_estetica.domain;

public class Paginacao {
    private int pagina;
    private int tamanho;

    public Paginacao(int pagina, int tamanho){
        this.pagina = pagina;
        this.tamanho = tamanho;
    }

    public int getPagina(){
        return pagina;
    }

    public int getTamanho(){
        return tamanho;
    }
}
