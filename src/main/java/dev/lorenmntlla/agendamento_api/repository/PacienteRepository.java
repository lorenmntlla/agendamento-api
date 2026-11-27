package dev.lorenmntlla.agendamento_api.repository;

import dev.lorenmntlla.agendamento_api.domain.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    boolean existsByCpf(String cpf);
    Optional<Paciente> findByCpf(String cpf);
}
