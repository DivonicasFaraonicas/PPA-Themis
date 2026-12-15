package com.ifba.themis.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class MedidaProtetiva {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String numeroProcesso;
    private String descricao;
    private LocalDate dataInicio;
    @Column(nullable = false)
    private LocalDate dataVencimento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusMedida status = StatusMedida.ATIVA;

    @ManyToOne
    private Vitima vitima;
    @ManyToOne
    private Agressor agressor;
}
