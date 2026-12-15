package com.ifba.themis.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Agente {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length = 100)
    private String nome;
    @Column(length = 20)
    private String matricula;
    @Column(length = 50)
    private String posto;
    @Column(length = 15)
    private String telefone;
}
