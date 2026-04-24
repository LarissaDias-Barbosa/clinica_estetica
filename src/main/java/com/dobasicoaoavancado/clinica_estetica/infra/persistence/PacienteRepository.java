package com.dobasicoaoavancado.clinica_estetica.infra.persistence;

import com.dobasicoaoavancado.clinica_estetica.domain.entitie.paciente.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}
