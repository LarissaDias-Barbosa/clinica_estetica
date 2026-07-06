package com.dobasicoaoavancado.clinica_estetica.application.usecases;

import com.dobasicoaoavancado.clinica_estetica.application.gateways.RepositorioDePaciente;
import com.dobasicoaoavancado.clinica_estetica.domain.Paginacao;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.Paciente;

import java.util.List;

public class ListarPacienteAgendado {

    public final RepositorioDePaciente repositorioDePaciente;

    public ListarPacienteAgendado(RepositorioDePaciente repositorioDePaciente) {
        this.repositorioDePaciente = repositorioDePaciente;
    }

    public List<Paciente> executar(Paginacao paginacao){
        return repositorioDePaciente
                .listarPaginado(paginacao)
                .stream()
                .filter(Paciente::possuiConsultaMarcada)
                .toList();
    }
}
