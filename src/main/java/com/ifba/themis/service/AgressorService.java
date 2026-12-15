package com.ifba.themis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ifba.themis.model.Agressor;
import com.ifba.themis.repository.AgressorRepository;

@Service
public class AgressorService {

    @Autowired
    private AgressorRepository repository;

    public List<Agressor> listar() {
        return repository.findAll();
    }

    public Agressor buscar(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agressor não encontrado"));
    }

    public Agressor buscarPorCpf(String cpf) {
        return repository.findByCpf(cpf)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agressor não encontrado"));
    }

    public Agressor salvar(Agressor agressor) {
        if (agressor.getId() == 0 && repository.findByCpf(agressor.getCpf()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "CPF já cadastrado");
        }
        return repository.save(agressor);
    }

    public void deletar(int id) {
        repository.deleteById(id);
    }
}
