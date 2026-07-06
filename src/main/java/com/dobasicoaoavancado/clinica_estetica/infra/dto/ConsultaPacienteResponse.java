package com.dobasicoaoavancado.clinica_estetica.infra.dto;

import com.dobasicoaoavancado.clinica_estetica.domain.Documento;

import java.time.LocalDate;

public record ConsultaPacienteResponse(
        Long id,
        String nome,
        LocalDate nascimento,
        Documento documento
) {


}
