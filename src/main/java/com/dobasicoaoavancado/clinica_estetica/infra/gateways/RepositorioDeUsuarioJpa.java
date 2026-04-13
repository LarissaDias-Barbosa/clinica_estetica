package com.dobasicoaoavancado.clinica_estetica.infra.gateways;

import com.dobasicoaoavancado.clinica_estetica.application.gateways.RepositorioDePaciente;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.paciente.Paciente;

import java.util.List;

public class RepositorioDeUsuarioJpa implements RepositorioDePaciente {
    @Override
    public Paciente cadastrarPaciente(Paciente paciente) {
        return paciente;
    }

    @Override
    public List<Paciente> listarTodos() {
        return List.of();
    }

}
