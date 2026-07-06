package com.dobasicoaoavancado.clinica_estetica.config;

import com.dobasicoaoavancado.clinica_estetica.application.gateways.RepositorioDePaciente;
import com.dobasicoaoavancado.clinica_estetica.application.usecases.AgendarPaciente;
import com.dobasicoaoavancado.clinica_estetica.application.usecases.CadastrarPaciente;
import com.dobasicoaoavancado.clinica_estetica.application.usecases.ListarPacienteAgendado;
import com.dobasicoaoavancado.clinica_estetica.domain.Paginacao;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.Paciente;
import com.dobasicoaoavancado.clinica_estetica.infra.gateways.PacienteEntityMapper;
import com.dobasicoaoavancado.clinica_estetica.infra.gateways.RepositorioDePacienteJpa;
import com.dobasicoaoavancado.clinica_estetica.infra.persistence.PacienteRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class PacienteConfig {

    @Bean
    public CadastrarPaciente cadastrarPaciente(RepositorioDePaciente repositorioDePaciente){
        return new CadastrarPaciente(repositorioDePaciente);
    }

    @Bean
    public AgendarPaciente agendarPaciente(RepositorioDePaciente repositorioDePaciente){
        return new AgendarPaciente(repositorioDePaciente);
    }


    @Bean
    RepositorioDePacienteJpa criarRepositorioJpa(PacienteRepository repositorio, PacienteEntityMapper mapper){
        return new RepositorioDePacienteJpa(repositorio, mapper);
    }

    @Bean
    public ListarPacienteAgendado pacienteAgendado(RepositorioDePaciente repositorioDePaciente){
        return new ListarPacienteAgendado(repositorioDePaciente);
    }

    @Bean
    public PacienteEntityMapper pacienteEntityMapper() {
        return new PacienteEntityMapper();
    }

     // No projeto dda instrutora nesta classe do pacote config, ela inseriu outros dois beans não pertencentes ao caso de uso(usecases)
}
