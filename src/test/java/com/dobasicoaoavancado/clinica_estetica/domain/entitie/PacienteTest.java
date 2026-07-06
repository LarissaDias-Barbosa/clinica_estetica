package com.dobasicoaoavancado.clinica_estetica.domain.entitie;

import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PacienteTest {

    @Test
    public void naoDeveCadastrarPacienteComDocumentoInvalido(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Documento("123"));
    }

    @Test
    public void deveRetornarTrueQuandoPacienteForMaiorDeIdade(){
        Documento doc = new Documento("123.456.789-89");
        Paciente paciente = new Paciente(1L, "Maria", LocalDate.parse("2000-10-05"), doc);

        assertTrue(paciente.maiorDeIdade());
    }

}