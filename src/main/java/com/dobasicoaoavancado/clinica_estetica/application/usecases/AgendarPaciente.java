package com.dobasicoaoavancado.clinica_estetica.application.usecases;

import com.dobasicoaoavancado.clinica_estetica.application.gateways.RepositorioDePaciente;
import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.paciente.Paciente;

public class AgendarPaciente {

    private final RepositorioDePaciente repositorio;

    public AgendarPaciente(RepositorioDePaciente repositorio) {
        this.repositorio = repositorio;
    }

    public void agendarPaciente(Paciente paciente){
        if(!paciente.podeAgendar()){
            throw new IllegalArgumentException("Paciente menor de idade");
        }

        repositorio.save(paciente);
    }
}
