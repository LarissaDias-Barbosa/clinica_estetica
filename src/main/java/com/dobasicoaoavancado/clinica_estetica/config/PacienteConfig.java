package com.dobasicoaoavancado.clinica_estetica.config;

import com.dobasicoaoavancado.clinica_estetica.application.gateways.RepositorioDePaciente;
import com.dobasicoaoavancado.clinica_estetica.application.usecases.CadastrarPaciente;
import org.springframework.context.annotation.Bean;

public class PacienteConfig {

    @Bean
    public void CadastrarPaciente(RepositorioDePaciente repositorioDePaciente){
        return new CadastrarPaciente(repositorioDePaciente);
    }
}
