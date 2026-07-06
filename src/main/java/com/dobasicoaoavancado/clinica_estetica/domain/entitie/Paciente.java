package com.dobasicoaoavancado.clinica_estetica.domain.entitie;


import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.exceptions.PacienteMenorDeIdadeException;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.exceptions.PacienteNaoPossuiConsultaMarcadaException;

import java.time.LocalDate;
import java.time.Period;

public class Paciente {

    private Long id;
    private String nome;
    private LocalDate Nascimento;
    private Documento documento;
    private boolean consulta;

    public Paciente(String nome, LocalDate Nascimento, Documento documento){
        this.nome = nome;
        this.Nascimento = Nascimento;
        this.documento = documento;
    }

    public Paciente(Long id,String nome, LocalDate Nascimento, Documento documento) {
        this.id = id;
        this.nome = nome;
        this.Nascimento = Nascimento;
        this.documento = documento;
    }

    public int getIdade(){
        return Period.between(this.Nascimento, LocalDate.now()).getYears();
    }

    public boolean possuiConsultaMarcada(){
        return consulta;
    }

    public void marcarConsulta(){
        this.consulta = true;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public boolean maiorDeIdade(){
        return getIdade() >= 18;
    }

    public void validarAgendamento(){
        if(!maiorDeIdade()){
            throw new PacienteMenorDeIdadeException("Não poderá marcar consulta, paciente menor de 18 anos");
        }

    }


}
