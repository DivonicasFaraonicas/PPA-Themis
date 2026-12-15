package com.ifba.themis.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ifba.themis.model.Vitima;

@Repository
public interface VitimaRepository extends JpaRepository<Vitima, Integer> {

    Optional<Vitima> findByCpf(String cpf);
}
