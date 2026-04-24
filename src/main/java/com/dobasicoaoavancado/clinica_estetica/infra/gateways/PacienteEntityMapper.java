package com.dobasicoaoavancado.clinica_estetica.infra.gateways;

import com.dobasicoaoavancado.clinica_estetica.domain.entitie.paciente.Paciente;
import com.dobasicoaoavancado.clinica_estetica.infra.persistence.PacienteEntity;

public class PacienteEntityMapper {

    PacienteEntity toEntity(Paciente paciente){
        return new PacienteEntity(
                paciente.getNome(),
                paciente.getNascimento(),
                paciente.getDocumento(),
                paciente.getAltura());
    }

    public Paciente toDomain(PacienteEntity pacienteEntity){
        return new Paciente(pacienteEntity.getNome(), pacienteEntity.getNascimento(), pacienteEntity.getDocumento(), pacienteEntity.getAltura());
    }
}
