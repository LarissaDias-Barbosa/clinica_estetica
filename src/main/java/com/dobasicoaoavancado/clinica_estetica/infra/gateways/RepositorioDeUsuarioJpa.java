package com.dobasicoaoavancado.clinica_estetica.infra.gateways;

import com.dobasicoaoavancado.clinica_estetica.application.gateways.RepositorioDePaciente;
import com.dobasicoaoavancado.clinica_estetica.domain.Paginacao;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.paciente.Paciente;
import com.dobasicoaoavancado.clinica_estetica.infra.persistence.PacienteEntity;
import com.dobasicoaoavancado.clinica_estetica.infra.persistence.PacienteRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

public class RepositorioDeUsuarioJpa implements RepositorioDePaciente {

    private final PacienteRepository pacienteRepository;
    private final PacienteEntityMapper pacienteMapper;

    public RepositorioDeUsuarioJpa(PacienteRepository pacienteRepository, PacienteEntityMapper pacienteMapper) {
        this.pacienteRepository = pacienteRepository;
        this.pacienteMapper = pacienteMapper;
    }

    @Override
    public Paciente cadastrarPaciente(Paciente paciente) {
        PacienteEntity entity = pacienteMapper.toEntity(paciente);
        PacienteEntity salvo = pacienteRepository.save(entity);
        return pacienteMapper.toDomain(salvo);
    }

    @Override
    public Paciente agendarPaciente(Paciente paciente) {
        PacienteEntity entity = pacienteMapper.toEntity(paciente);
        PacienteEntity agendar = pacienteRepositry.save(entity);
        return pacienteMapper.toDomain(agendar);
    }


    @Override
    public List<Paciente> listarPaginado(Paginacao paginacao) {
       Pageable pageable = PageRequest.of(
               paginacao.getPagina(),
               paginacao.getTamanho()
       );
        return pacienteRepository.findAll(pageable)
                .getContent()
                .stream()
                .map(p ->pacienteMapper::toDomain)
                .collect(Collectors.toList());
    }
}
