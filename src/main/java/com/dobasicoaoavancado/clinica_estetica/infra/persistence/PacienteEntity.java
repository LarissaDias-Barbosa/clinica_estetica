package com.dobasicoaoavancado.clinica_estetica.infra.persistence;

import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table
public class PacienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private LocalDate dataNascimento;
    private Documento documento;
    private double altura;
}
