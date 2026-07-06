package com.dobasicoaoavancado.clinica_estetica.application.gateways;

import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import com.dobasicoaoavancado.clinica_estetica.domain.Paginacao;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.Paciente;

import java.util.List;
import java.util.Optional;

public interface RepositorioDePaciente {

    Paciente cadastrarPaciente(Paciente paciente);

    Paciente agendarPaciente(Paciente paciente);

    Optional<Paciente> buscarPorDocumento(Documento documento);

    List<Paciente> listarPaginado(Paginacao paginacao);
}
