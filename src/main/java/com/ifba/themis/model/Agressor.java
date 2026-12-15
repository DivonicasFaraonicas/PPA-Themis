package com.ifba.themis.model;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class Agressor extends Pessoa {
    private String historicoJudicial;
}
