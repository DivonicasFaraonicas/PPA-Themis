package com.ifba.themis.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ifba.themis.model.Ronda;
import com.ifba.themis.model.SituacaoRonda;

@Repository
public interface RondaRepository extends JpaRepository<Ronda, Integer> {

    List<Ronda> findBySituacao(SituacaoRonda situacao);
    long countBySituacao(SituacaoRonda situacao);
}
