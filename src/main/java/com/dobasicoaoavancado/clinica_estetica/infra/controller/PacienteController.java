package com.dobasicoaoavancado.clinica_estetica.infra.controller;

import com.dobasicoaoavancado.clinica_estetica.application.usecases.AgendarPaciente;
import com.dobasicoaoavancado.clinica_estetica.application.usecases.CadastrarPaciente;
import com.dobasicoaoavancado.clinica_estetica.domain.entitie.paciente.Paciente;
import com.dobasicoaoavancado.clinica_estetica.infra.dto.PacienteRequest;
import com.dobasicoaoavancado.clinica_estetica.infra.dto.PacienteResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/paciente")
public class PacienteController {

    private final AgendarPaciente agendarPaciente;
    private final CadastrarPaciente cadastrarPaciente;

    public PacienteController(AgendarPaciente agendarPaciente, CadastrarPaciente cadastrarPaciente) {
        this.agendarPaciente = agendarPaciente;
        this.cadastrarPaciente = cadastrarPaciente;
    }


    @PostMapping("/{id}")
    public ResponseEntity<PacienteResponse> cadastrarPaciente(@RequestBody PacienteRequest dto){
        PacienteResponse salvo = cadastrarPaciente(new Paciente(dto.nome(), dto.nascimento()));
        return new PacienteResponse(salvo.getNome(), salvo.getNascimento());
    }

    @GetMapping
    public PacienteResponse detalhar(@PathVariable Long id){
        var paciente = repository.getReferenceById(id);
        return new PacienteResponse(paciente);
    }


}
