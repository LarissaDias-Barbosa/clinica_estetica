package com.dobasicoaoavancado.clinica_estetica.domain.entitie.paciente;


import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.exceptions.PacienteMenorDeIdadeException;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.exceptions.PacientePossuiConsultaMarcadaException;

import java.time.LocalDate;
import java.time.Period;

public class Paciente {

    private String nome;
    private LocalDate Nascimento;
    private Documento documento;
    private double altura;

    public Paciente(String nome, LocalDate Nascimento, Documento documento, double altura) {
        this.nome = nome;
        this.Nascimento = Nascimento;
        this.documento = documento;
    }

    public int getIdade(){
        return Period.between(this.Nascimento, LocalDate.now()).getYears();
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

    public LocalDate getNascimento() {
        return Nascimento;
    }

    public void setNascimento(LocalDate dataNascimento) {
        this.Nascimento = dataNascimento;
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

    public boolean MaiorDeIdade(){
        return getIdade() >= 18;
    }

    public boolean possuiConsultaMarcada;

    public void validarAgendamento(){
        if(!MaiorDeIdade()){
            throw new PacienteMenorDeIdadeException();
        }

        if(possuiConsultaMarcada){
            throw new PacientePossuiConsultaMarcadaException();
        }
    }

    public void validarCadastro(){
        if(!MaiorDeIdade()){
            throw new PacienteMenorDeIdadeException();
        }
    }


    public void setAltura(double altura) {
        this.altura = altura;
    }

}
