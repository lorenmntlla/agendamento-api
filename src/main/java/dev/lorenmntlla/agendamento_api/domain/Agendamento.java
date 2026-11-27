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
    private LocalDateTime dataHora;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 9)
    private StatusAgendamento status = StatusAgendamento.AGENDADO;

    protected Agendamento() {
    }

    public Agendamento(Paciente paciente, Profissional profissional, Unidade unidade, LocalDateTime dataHora) {
        this.paciente = paciente;
        this.profissional = profissional;
        this.unidade = unidade;
        this.dataHora = dataHora;

    }

    public void cancelar() {
        if (status == StatusAgendamento.REALIZADO)
            throw new IllegalStateException("Agendamento já realizado não pode ser cancelado.");

        this.status = StatusAgendamento.CANCELADO;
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

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public StatusAgendamento getStatus() {
        return status;
    }
}