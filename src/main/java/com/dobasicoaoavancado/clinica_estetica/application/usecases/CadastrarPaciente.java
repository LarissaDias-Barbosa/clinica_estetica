package com.dobasicoaoavancado.clinica_estetica.application.usecases;

import com.dobasicoaoavancado.clinica_estetica.application.gateways.RepositorioDePaciente;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.paciente.Paciente;


public class CadastrarPaciente {


    private final RepositorioDePaciente repositorio;

    public CadastrarPaciente(RepositorioDePaciente repositorio) {
        this.repositorio = repositorio;
    }

    public void CadastrarPaciente(Paciente paciente){
        if(!paciente.MaiorDeIdade()){
            throw new IllegalArgumentException("Paciente é menor de idade");
        }

        repositorio.save(paciente);
    }


}
