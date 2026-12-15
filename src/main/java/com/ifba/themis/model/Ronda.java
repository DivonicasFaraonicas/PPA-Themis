package com.ifba.themis.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Ronda {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private LocalDateTime data_hora;
    private String local;
    private String regiao;

    private Double latitude;
    private Double longitude;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SituacaoRonda situacao;

    @Column(length = 1000)
    private String observacoes;

    @ManyToMany
    private List<Vitima> vitimas;
    @ManyToMany
    private List<Agente> agentes;
}
