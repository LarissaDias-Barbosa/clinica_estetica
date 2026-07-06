package com.dobasicoaoavancado.clinica_estetica.infra.dto;

import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record PacienteResponse(Long id,
                               @NotBlank String nome,
                               LocalDate nascimento,
                               @NotNull Documento documento
                               ) {
}
