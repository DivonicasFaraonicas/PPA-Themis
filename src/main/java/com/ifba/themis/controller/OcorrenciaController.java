package com.ifba.themis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ifba.themis.model.Ocorrencia;
import com.ifba.themis.model.StatusOcorrencia;
import com.ifba.themis.service.OcorrenciaService;

@RestController
@RequestMapping("/ocorrencias")
public class OcorrenciaController {

    @Autowired
    private OcorrenciaService service;

    @GetMapping
    public List<Ocorrencia> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Ocorrencia buscar(@PathVariable int id) {
        return service.buscar(id);
    }

    @GetMapping("/ronda/{rondaId}")
    public List<Ocorrencia> porRonda(@PathVariable int rondaId) {
        return service.porRonda(rondaId);
    }

    @GetMapping("/status/{status}")
    public List<Ocorrencia> porStatus(@PathVariable StatusOcorrencia status) {
        return service.porStatus(status);
    }

    @PostMapping
    public Ocorrencia criar(@RequestBody Ocorrencia ocorrencia) {
        return service.salvar(ocorrencia);
    }

    @PutMapping("/{id}")
    public Ocorrencia atualizar(@PathVariable int id, @RequestBody Ocorrencia ocorrencia) {
        ocorrencia.setId(id);
        return service.salvar(ocorrencia);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id) {
        service.deletar(id);
    }
}
