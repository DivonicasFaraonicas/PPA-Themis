package com.ifba.themis.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ifba.themis.model.MedidaProtetiva;
import com.ifba.themis.service.MedidaProtetivaService;

@RestController
@RequestMapping("/medidas")
public class MedidaProtetivaController {

    @Autowired
    private MedidaProtetivaService service;

    @GetMapping
    public List<MedidaProtetiva> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public MedidaProtetiva buscar(@PathVariable int id) {
        return service.buscar(id);
    }

    @GetMapping("/alertas")
    public Map<String, Object> alertas(@RequestParam(defaultValue = "30") int dias) {
        return service.alertas(dias);
    }

    @PostMapping
    public MedidaProtetiva criar(@RequestBody MedidaProtetiva medida) {
        return service.salvar(medida);
    }

    @PutMapping("/{id}")
    public MedidaProtetiva atualizar(@PathVariable int id, @RequestBody MedidaProtetiva medida) {
        medida.setId(id);
        return service.salvar(medida);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id) {
        service.deletar(id);
    }
}
