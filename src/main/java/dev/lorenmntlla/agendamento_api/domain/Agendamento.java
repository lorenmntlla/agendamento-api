package dev.lorenmntlla.agendamento_api.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "agendamentos")
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Profissional profissional;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Unidade unidade;

    @Column(nullable = false)
    private LocalDateTime inicio;

    @Column(nullable = false)
    private LocalDateTime fim;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 9)
    private StatusAgendamento status;

    protected Agendamento() {
    }

    public Agendamento(Paciente paciente, Profissional profissional, Unidade unidade, LocalDateTime inicio, LocalDateTime fim) {
        this.paciente = Objects.requireNonNull(paciente);
        this.profissional = Objects.requireNonNull(profissional);
        this.unidade = Objects.requireNonNull(unidade);
        this.inicio = Objects.requireNonNull(inicio);
        this.fim = Objects.requireNonNull(fim);
        this.status = StatusAgendamento.AGENDADO;
    }

    public void confirmar() {
        if (status != StatusAgendamento.AGENDADO)
            throw new IllegalStateException("Apenas agendamentos AGENDADOS podem ser confirmados.");

        status = StatusAgendamento.CONFIRMADO;
    }

    public void realizar() {
        if (status != StatusAgendamento.CONFIRMADO)
            throw new IllegalStateException("Apenas agendamentos CONFIRMADOS podem ser realizados");

        status = StatusAgendamento.REALIZADO;
    }

    public void cancelar() {
        if (status != StatusAgendamento.CONFIRMADO && status != StatusAgendamento.AGENDADO)
            throw new IllegalStateException("Apenas agendamentos CONFIRMADOS ou AGENDADOS podem ser cancelados");

        status = StatusAgendamento.CANCELADO;
    }

    public Long getId() {
        return id;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public Unidade getUnidade() {
        return unidade;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public LocalDateTime getFim() {
        return fim;
    }

    public StatusAgendamento getStatus() {
        return status;
    }
}
