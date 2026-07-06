package com.dobasicoaoavancado.clinica_estetica.application.usecases;

import com.dobasicoaoavancado.clinica_estetica.application.gateways.RepositorioDePaciente;
import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.Paciente;

import java.util.Optional;


public class AgendarPaciente {

    private final RepositorioDePaciente repositorio;

    public AgendarPaciente(RepositorioDePaciente repositorio) {
        this.repositorio = repositorio;
    }

    public Paciente agendarPaciente(Documento documento){

        Paciente paciente = repositorio.buscarPorDocumento(documento)
                .orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado"));

        if(paciente.possuiConsultaMarcada()){
            throw new IllegalArgumentException("Paciente, já possui uma consulta agendada");
        }

        paciente.validarAgendamento();

        return repositorio.agendarPaciente(paciente);
    }

    //PRECISO TERMINAR ESTE PROJETO FUNCIONANDO
    //PROJETO SAFEPAS PRECISO CONTRIBUIR , E TERMINAR OUTROS DOIS PROJETOS QUE ESTÃO PARADOS
    //abrigo de animais , e microsserviços 

}
