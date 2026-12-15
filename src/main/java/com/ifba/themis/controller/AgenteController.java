package com.ifba.themis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ifba.themis.model.Agente;
import com.ifba.themis.service.AgenteService;

@RestController
@RequestMapping("/agentes")
public class AgenteController {

    @Autowired
    private AgenteService service;

    @GetMapping
    public List<Agente> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Agente buscar(@PathVariable int id) {
        return service.buscar(id);
    }

    @PostMapping
    public Agente criar(@RequestBody Agente agente) {
        return service.salvar(agente);
    }

    @PutMapping("/{id}")
    public Agente atualizar(@PathVariable int id, @RequestBody Agente agente) {
        agente.setId(id);
        return service.salvar(agente);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id) {
        service.deletar(id);
    }
}
