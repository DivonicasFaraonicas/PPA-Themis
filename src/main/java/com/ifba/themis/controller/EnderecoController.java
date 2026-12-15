package com.ifba.themis.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ifba.themis.model.Endereco;
import com.ifba.themis.service.EnderecoService;

@RestController
@RequestMapping("/enderecos")
public class EnderecoController {

    @Autowired
    private EnderecoService service;

    @GetMapping("/gps")
    public Endereco buscarPorGps(@RequestParam double latitude, @RequestParam double longitude) {
        return service.buscarPorGps(latitude, longitude);
    }
}
