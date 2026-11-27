package dev.lorenmntlla.agendamento_api.repository;

import dev.lorenmntlla.agendamento_api.domain.Agendamento;
import dev.lorenmntlla.agendamento_api.domain.StatusAgendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    @Query("""
            select count(a) > 0 from Agendamento a
            where a.profissional.id = :profissionalId
            and a.status <> StatusAgendamento.CANCELADO
            and a.inicio > :fim
            and a.fim < :inicio
            """)
    boolean existeConflito(Long profissionalId, LocalDateTime inicio, LocalDateTime fim);
}
