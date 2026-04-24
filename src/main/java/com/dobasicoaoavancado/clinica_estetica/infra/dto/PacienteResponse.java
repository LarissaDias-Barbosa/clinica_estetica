package com.dobasicoaoavancado.clinica_estetica.infra.dto;

import com.dobasicoaoavancado.clinica_estetica.domain.Documento;

import java.time.LocalDate;

public record PacienteResponse(Long id,
                               String nome,
                               LocalDate nascimento
                               ) {
}
