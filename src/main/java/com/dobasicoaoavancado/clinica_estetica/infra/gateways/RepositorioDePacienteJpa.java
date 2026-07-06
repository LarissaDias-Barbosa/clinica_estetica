package com.dobasicoaoavancado.clinica_estetica.infra.gateways;

import com.dobasicoaoavancado.clinica_estetica.application.gateways.RepositorioDePaciente;
import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import com.dobasicoaoavancado.clinica_estetica.domain.Paginacao;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.Paciente;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.exceptions.PacienteNaoPossuiConsultaMarcadaException;
import com.dobasicoaoavancado.clinica_estetica.infra.persistence.PacienteEntity;
import com.dobasicoaoavancado.clinica_estetica.infra.persistence.PacienteRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class RepositorioDePacienteJpa implements RepositorioDePaciente {

    private final PacienteRepository repositorio;
    private final PacienteEntityMapper pacienteMapper;

    public RepositorioDePacienteJpa(PacienteRepository repositorio, PacienteEntityMapper pacienteMapper) {
        this.repositorio =repositorio;
        this.pacienteMapper = pacienteMapper;
    }

    @Override
    public Paciente cadastrarPaciente(Paciente paciente) {
        PacienteEntity entity = pacienteMapper.toEntity(paciente);
        PacienteEntity salvo = repositorio.save(entity);
        return pacienteMapper.toDomain(salvo);
    }

    @Override
    public Paciente buscarPorId(Long id) {
        return null;
    }

    @Override
    public Paciente agendarPaciente(Paciente paciente) {
        PacienteEntity entity = pacienteMapper.toEntity(paciente); //aqui acontece a conversão do objeto paciente, para pacienteEntity
        PacienteEntity atualizar = repositorio.save(entity); // Spring salva para gravar o paciente
        return pacienteMapper.toDomain(atualizar); // Depois de salvar converte novamente de pacienteEntity para o objeto paciente
    }

    @Override
    public Optional<Paciente> buscarPorDocumento(Documento documento) {
        return Optional.empty();
    }

    @Override
    public List<Paciente> listarPaginado(Paginacao paginacao) {
       Pageable pageable = PageRequest.of(
               paginacao.getPagina(),
               paginacao.getTamanho()
       );
        return repositorio.findAll(pageable)
                .getContent()
                .stream()
                .map(pacienteMapper::toDomain)
                .collect(Collectors.toList());
    }

    //REFATORAR DUPLICAÇÕES AQUI
}
