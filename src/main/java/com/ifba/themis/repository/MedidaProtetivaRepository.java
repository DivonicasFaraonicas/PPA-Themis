package com.ifba.themis.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ifba.themis.model.MedidaProtetiva;
import com.ifba.themis.model.StatusMedida;

@Repository
public interface MedidaProtetivaRepository extends JpaRepository<MedidaProtetiva, Integer> {

    List<MedidaProtetiva> findByStatus(StatusMedida status);
    List<MedidaProtetiva> findByVitimaId(int vitimaId);
    List<MedidaProtetiva> findByAgressorId(int agressorId);
    long countByStatus(StatusMedida status);
}
