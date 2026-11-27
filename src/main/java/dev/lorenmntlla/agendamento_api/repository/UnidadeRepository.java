package dev.lorenmntlla.agendamento_api.repository;

import dev.lorenmntlla.agendamento_api.domain.Unidade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UnidadeRepository extends JpaRepository<Unidade, Long> {
    boolean existsByCepAndNumero(String cep, String numero);
    Optional<Unidade> findByCepAndNumero(String cep, String numero);
}
