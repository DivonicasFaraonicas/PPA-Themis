package com.ifba.themis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ifba.themis.model.Agente;
import com.ifba.themis.repository.AgenteRepository;

@Service
public class AgenteService {

    @Autowired
    private AgenteRepository repository;

    public List<Agente> listar() {
        return repository.findAll();
    }

    public Agente buscar(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agente não encontrado"));
    }

    public Agente salvar(Agente agente) {
        return repository.save(agente);
    }

    public void deletar(int id) {
        repository.deleteById(id);
    }
}
