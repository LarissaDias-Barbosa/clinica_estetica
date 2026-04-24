package com.dobasicoaoavancado.clinica_estetica.infra.persistence;

import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name= "Paciente")
public class PacienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private LocalDate nascimento;
    private Documento documento;
    private double altura;

    public PacienteEntity(String nome, LocalDate nascimento, Documento documento, double altura) {
        this.nome = nome;
        this.nascimento = nascimento;
        this.documento = documento;
        this.altura = altura;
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
        return nascimento;
    }

    public void setNascimento(LocalDate dataNascimento) {
        this.nascimento = dataNascimento;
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

    @Override
    public String toString() {
        return "PacienteEntity{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", dataNascimento=" + nascimento +
                ", documento=" + documento +
                ", altura=" + altura +
                '}';
    }
}
