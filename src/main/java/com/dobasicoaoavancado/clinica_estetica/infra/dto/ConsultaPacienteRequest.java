package com.dobasicoaoavancado.clinica_estetica.infra.dto;

import com.dobasicoaoavancado.clinica_estetica.domain.Documento;

import java.time.LocalDate;

public record ConsultaPacienteRequest(
        String nome,
        LocalDate nascimento,
        Documento documento
) {

}
