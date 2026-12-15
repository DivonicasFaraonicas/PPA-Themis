package com.ifba.themis.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Vitima extends Pessoa {
    @Column(length = 100)
    private String contato_emergencia;
}
