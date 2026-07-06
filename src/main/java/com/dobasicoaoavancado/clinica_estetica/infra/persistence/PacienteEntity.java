package com.dobasicoaoavancado.clinica_estetica.infra.persistence;

import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name= "paciente")
public class PacienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private LocalDate nascimento;
    private Documento documento;

    public PacienteEntity(Long id, String nome, LocalDate nascimento, Documento documento) {
        this.id = id;
        this.nome = nome;
        this.nascimento = nascimento;
        this.documento = documento;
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

    @Override
    public String toString() {
        return "PacienteEntity{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", dataNascimento=" + nascimento +
                ", documento=" + documento +
                '}';
    }
}
