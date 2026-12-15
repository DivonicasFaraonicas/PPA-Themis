package com.ifba.themis.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Endereco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // GPS é opcional: dá para cadastrar o endereço digitando
    private Double latitude;
    private Double longitude;

    @Column(name = "endereco_completo", length = 500)
    private String enderecoCompleto;

    @Column(length = 200)
    private String logradouro;

    @Column(length = 20)
    private String numero;

    @Column(length = 150)
    private String bairro;

    @Column(length = 150)
    private String cidade;

    @Column(length = 100)
    private String estado;

    @Column(length = 100)
    private String pais;

    @Column(length = 20)
    private String cep;

    // Identificador do local no Google Maps
    @Column(name = "place_id", length = 255)
    private String placeId;
}
