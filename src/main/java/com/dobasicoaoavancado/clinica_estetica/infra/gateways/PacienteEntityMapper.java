package com.dobasicoaoavancado.clinica_estetica.infra.gateways;

import com.dobasicoaoavancado.clinica_estetica.domain.entitie.Paciente;
import com.dobasicoaoavancado.clinica_estetica.infra.persistence.PacienteEntity;
import org.springframework.stereotype.Component;


public class PacienteEntityMapper {

    PacienteEntity toEntity(Paciente paciente){
        return new PacienteEntity(
                paciente.getId(),
                paciente.getNome(),
                paciente.getNascimento(),
                paciente.getDocumento()
        );
    }

    public Paciente toDomain(PacienteEntity pacienteEntity){
        return new Paciente(pacienteEntity.getNome(), pacienteEntity.getNascimento(), pacienteEntity.getDocumento());
    }
}
