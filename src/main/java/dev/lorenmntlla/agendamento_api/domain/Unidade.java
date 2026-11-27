package dev.lorenmntlla.agendamento_api.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "unidades")
public class Unidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 128)
    private String nome;

    @Column(nullable = false, unique = true, length = 8)
    private String cep;

    @Column(nullable = false, unique = true, length = 8)
    private Integer numero;

    protected Unidade() {
    }

    public Unidade(String nome, String cep, Integer numero) {
        this.nome = nome;
        this.cep = cep;
        this.numero = numero;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCep() {
        return cep;
    }

    public Integer getNumero() {
        return numero;
    }
}