package com.dobasicoaoavancado.clinica_estetica.domain.entitie.paciente;

import com.dobasicoaoavancado.clinica_estetica.domain.Documento;

import java.time.LocalDate;
import java.time.Period;

public class Paciente {

    private String nome;
    private LocalDate dataNascimento;
    private Documento documento;
    private double altura;

    public Paciente(String nome, LocalDate dataNascimento, Documento documento, double altura) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.documento = documento;
    }

    public boolean MaiorDeIdade(){
        return Period.between(this.dataNascimento, LocalDate.now()).getYears() >= 18;
    }

    public boolean PodeAgendar(){
        return MaiorDeIdade();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Documento getDocumento() {
        return documento;
    }

    public void setDocumento(Documento documento) {
        this.documento = documento;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
}
