package com.ifba.themis.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ifba.themis.model.Agente;

@Repository
public interface AgenteRepository extends JpaRepository<Agente, Integer> {

    Optional<Agente> findByMatricula(String matricula);
}
