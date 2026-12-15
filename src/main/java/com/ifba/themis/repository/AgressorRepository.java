package com.ifba.themis.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ifba.themis.model.Agressor;

@Repository
public interface AgressorRepository extends JpaRepository<Agressor, Integer> {

    Optional<Agressor> findByCpf(String cpf);
}
