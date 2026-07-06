package com.dobasicoaoavancado.clinica_estetica.infra.controller;

import com.dobasicoaoavancado.clinica_estetica.application.usecases.AgendarPaciente;
import com.dobasicoaoavancado.clinica_estetica.application.usecases.CadastrarPaciente;
import com.dobasicoaoavancado.clinica_estetica.application.usecases.ListarPacienteAgendado;
import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import com.dobasicoaoavancado.clinica_estetica.domain.Paginacao;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.Paciente;
import com.dobasicoaoavancado.clinica_estetica.infra.dto.ConsultaPacienteRequest;
import com.dobasicoaoavancado.clinica_estetica.infra.dto.ConsultaPacienteResponse;
import com.dobasicoaoavancado.clinica_estetica.infra.dto.PacienteRequest;
import com.dobasicoaoavancado.clinica_estetica.infra.dto.PacienteResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paciente")
public class PacienteController {

    private final AgendarPaciente agendarPaciente;
    private final CadastrarPaciente cadastrarPaciente;
    private final ListarPacienteAgendado pacienteAgendado;


    public PacienteController(AgendarPaciente agendarPaciente, CadastrarPaciente cadastrarPaciente, ListarPacienteAgendado pacienteAgendado) {
        this.agendarPaciente = agendarPaciente;
        this.cadastrarPaciente = cadastrarPaciente;
        this.pacienteAgendado = pacienteAgendado;
    }


    @PostMapping
    public ResponseEntity<PacienteResponse> cadastrarPaciente(@RequestBody PacienteRequest dto){
        var paciente = new Paciente(dto.nome(), dto.nascimento(), dto.documento());
        var salvo = cadastrarPaciente.cadastrarPaciente(paciente);

        var response = new PacienteResponse(salvo.getId(), salvo.getNome(), salvo.getNascimento(), salvo.getDocumento());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/consulta/agendamentos")
    public ResponseEntity<ConsultaPacienteResponse> agendarPaciente(@RequestBody ConsultaPacienteRequest request){

        Paciente paciente  = agendarPaciente.agendarPaciente(request.documento());

        ConsultaPacienteResponse response = new ConsultaPacienteResponse(
                  paciente.getId(),
                  paciente.getNome(),
                  paciente.getNascimento(),
                  paciente.getDocumento()
                );

        return ResponseEntity.ok(response);
    }


    @GetMapping("/agendados")
    public ResponseEntity<List<PacienteResponse>> listarPacienteAgendado() {

        Paginacao paginacao = new Paginacao(0, 10);

        List<Paciente> pacientes = pacienteAgendado.executar(paginacao);

        List<PacienteResponse> response = pacientes.stream()
                .map(p -> new PacienteResponse(
                        p.getId(),
                        p.getNome(),
                        p.getNascimento(),
                        p.getDocumento()))
                .toList();

       return ResponseEntity.ok(response);
    }

    // Voltar para refatorar amanhâ
}
