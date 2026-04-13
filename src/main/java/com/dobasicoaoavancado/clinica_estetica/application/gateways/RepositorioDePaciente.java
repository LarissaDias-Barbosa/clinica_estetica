package com.dobasicoaoavancado.clinica_estetica.application.gateways;

import com.dobasicoaoavancado.clinica_estetica.domain.entitie.paciente.Paciente;

import java.util.List;

public interface RepositorioDePaciente {

    Paciente cadastrarPaciente(Paciente paciente);

    List<Paciente> listarTodos();
}
