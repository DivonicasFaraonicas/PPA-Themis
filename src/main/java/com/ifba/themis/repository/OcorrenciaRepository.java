package com.ifba.themis.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ifba.themis.model.Ocorrencia;
import com.ifba.themis.model.StatusOcorrencia;
import com.ifba.themis.model.TipoViolencia;

@Repository
public interface OcorrenciaRepository extends JpaRepository<Ocorrencia, Integer> {

    List<Ocorrencia> findByTipoViolencia(TipoViolencia tipoViolencia);
    List<Ocorrencia> findByStatus(StatusOcorrencia status);
    List<Ocorrencia> findByRondaId(int rondaId);
    List<Ocorrencia> findByVitimaId(int vitimaId);
    List<Ocorrencia> findByAgressorId(int agressorId);
}
