package com.ifba.themis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ifba.themis.model.Ronda;
import com.ifba.themis.model.SituacaoRonda;
import com.ifba.themis.service.RondaService;

@RestController
@RequestMapping("/rondas")
public class RondaController {

    @Autowired
    private RondaService service;

    @GetMapping
    public List<Ronda> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Ronda buscar(@PathVariable int id) {
        return service.buscar(id);
    }


    @GetMapping("/situacao/{situacao}")
    public List<Ronda> porSituacao(@PathVariable SituacaoRonda situacao) {
        return service.porSituacao(situacao);
    }

    @PostMapping
    public Ronda criar(@RequestBody Ronda ronda) {
        return service.salvar(ronda);
    }

    @PutMapping("/{id}")
    public Ronda atualizar(@PathVariable int id, @RequestBody Ronda ronda) {
        ronda.setId(id);
        return service.salvar(ronda);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id) {
        service.deletar(id);
    }
}
