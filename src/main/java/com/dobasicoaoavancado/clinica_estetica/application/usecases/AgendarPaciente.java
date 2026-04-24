package com.dobasicoaoavancado.clinica_estetica.application.usecases;

import com.dobasicoaoavancado.clinica_estetica.application.gateways.RepositorioDePaciente;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.paciente.Paciente;

public class AgendarPaciente {

    private final RepositorioDePaciente repositorio;

    public AgendarPaciente(RepositorioDePaciente repositorio) {
        this.repositorio = repositorio;
    }

    public Paciente AgendarPaciente(Paciente paciente){
        if(paciente == null){
            throw new IllegalArgumentException("Paciente, não pode ser nulo");
        }

        paciente.validarAgendamento();

        return repositorio.agendarPaciente(paciente);
    }

    public Paciente agendarPaciente(Paciente paciente){
        paciente.validarAgendamento();
        return repositorio.agendarPaciente(paciente);
    }
}
