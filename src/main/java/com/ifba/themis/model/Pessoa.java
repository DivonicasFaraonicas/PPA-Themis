package com.ifba.themis.model;

import com.ifba.themis.config.CriptografiaConverter;

import jakarta.persistence.*;
import lombok.Data;

@MappedSuperclass
@Data
public abstract class Pessoa {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length = 100)
    private String nome;

    // Salvos criptografados no banco (o texto criptografado é maior, por isso length 100)
    @Convert(converter = CriptografiaConverter.class)
    @Column(length = 100)
    private String cpf;
    @Convert(converter = CriptografiaConverter.class)
    @Column(length = 100)
    private String telefone;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "endereco_FK")
    private Endereco endereco;
}
