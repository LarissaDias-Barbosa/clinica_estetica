package com.dobasicoaoavancado.clinica_estetica.application.usecases;

import com.dobasicoaoavancado.clinica_estetica.application.gateways.RepositorioDePaciente;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.Paciente;


public class CadastrarPaciente {


    private final RepositorioDePaciente repositorio;

    public CadastrarPaciente(RepositorioDePaciente repositorio) {
        this.repositorio = repositorio;
    }

    public Paciente cadastrarPaciente(Paciente paciente) {
        if (paciente == null) {
            throw new RuntimeException("paciente, não pode ser nulo");
        }

        return repositorio.cadastrarPaciente(paciente);
    }

  //VOLTAR PARA REVISAR AMANHÂ

}
