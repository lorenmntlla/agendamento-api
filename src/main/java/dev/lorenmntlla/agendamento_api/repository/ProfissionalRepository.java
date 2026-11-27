package dev.lorenmntlla.agendamento_api.repository;

import dev.lorenmntlla.agendamento_api.domain.Profissional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfissionalRepository extends JpaRepository<Profissional, Long> {
    boolean existsByCpf(String cpf);
    Optional<Profissional> findByCpf(String cpf);
}
