package com.ifba.themis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ifba.themis.model.MedidaProtetiva;
import com.ifba.themis.model.Ocorrencia;
import com.ifba.themis.model.Vitima;
import com.ifba.themis.service.MedidaProtetivaService;
import com.ifba.themis.service.OcorrenciaService;
import com.ifba.themis.service.VitimaService;

@RestController
@RequestMapping("/vitimas")
public class VitimaController {

    @Autowired
    private VitimaService service;
    @Autowired
    private OcorrenciaService ocorrenciaService;
    @Autowired
    private MedidaProtetivaService medidaService;

    @GetMapping
    public List<Vitima> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Vitima buscar(@PathVariable int id) {
        return service.buscar(id);
    }

    @GetMapping("/cpf/{cpf}")
    public Vitima buscarPorCpf(@PathVariable String cpf) {
        return service.buscarPorCpf(cpf);
    }

    // histórico da vítima
    @GetMapping("/{id}/ocorrencias")
    public List<Ocorrencia> ocorrencias(@PathVariable int id) {
        return ocorrenciaService.porVitima(id);
    }

    @GetMapping("/{id}/medidas")
    public List<MedidaProtetiva> medidas(@PathVariable int id) {
        return medidaService.porVitima(id);
    }

    @PostMapping
    public Vitima criar(@RequestBody Vitima vitima) {
        return service.salvar(vitima);
    }

    @PutMapping("/{id}")
    public Vitima atualizar(@PathVariable int id, @RequestBody Vitima vitima) {
        vitima.setId(id);
        return service.salvar(vitima);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id) {
        service.deletar(id);
    }
}
