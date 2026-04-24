package com.dobasicoaoavancado.clinica_estetica.application.usecases;

import com.dobasicoaoavancado.clinica_estetica.application.gateways.RepositorioDePaciente;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.paciente.Paciente;


public class CadastrarPaciente {


    private final RepositorioDePaciente repositorio;

    public CadastrarPaciente(RepositorioDePaciente repositorio) {
        this.repositorio = repositorio;
    }

    public Paciente cadastrarPaciente(Paciente paciente){
        paciente.validarCadastro();
        return repositorio.cadastrarPaciente(paciente);
    }


}
