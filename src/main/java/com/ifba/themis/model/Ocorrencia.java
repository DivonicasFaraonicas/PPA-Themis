package com.ifba.themis.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Ocorrencia {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length = 1000)
    private String descricao;
    private LocalDateTime data_hora;

    @Enumerated(EnumType.STRING)
    private TipoViolencia tipoViolencia;

    @Enumerated(EnumType.STRING)
    private StatusOcorrencia status;

    @ManyToOne
    private Vitima vitima;
    @ManyToOne
    private Agressor agressor;
    @ManyToOne
    private Ronda ronda;
}
