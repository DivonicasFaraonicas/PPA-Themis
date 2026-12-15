package com.ifba.themis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ifba.themis.model.Agressor;
import com.ifba.themis.model.MedidaProtetiva;
import com.ifba.themis.model.Ocorrencia;
import com.ifba.themis.service.AgressorService;
import com.ifba.themis.service.MedidaProtetivaService;
import com.ifba.themis.service.OcorrenciaService;

@RestController
@RequestMapping("/agressores")
public class AgressorController {

    @Autowired
    private AgressorService service;
    @Autowired
    private OcorrenciaService ocorrenciaService;
    @Autowired
    private MedidaProtetivaService medidaService;

    @GetMapping
    public List<Agressor> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Agressor buscar(@PathVariable int id) {
        return service.buscar(id);
    }

    @GetMapping("/cpf/{cpf}")
    public Agressor buscarPorCpf(@PathVariable String cpf) {
        return service.buscarPorCpf(cpf);
    }

    // histórico do agressor
    @GetMapping("/{id}/ocorrencias")
    public List<Ocorrencia> ocorrencias(@PathVariable int id) {
        return ocorrenciaService.porAgressor(id);
    }

    @GetMapping("/{id}/medidas")
    public List<MedidaProtetiva> medidas(@PathVariable int id) {
        return medidaService.porAgressor(id);
    }

    @PostMapping
    public Agressor criar(@RequestBody Agressor agressor) {
        return service.salvar(agressor);
    }

    @PutMapping("/{id}")
    public Agressor atualizar(@PathVariable int id, @RequestBody Agressor agressor) {
        agressor.setId(id);
        return service.salvar(agressor);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id) {
        service.deletar(id);
    }
}
