package com.ifba.themis.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.ifba.themis.model.Usuario;
import com.ifba.themis.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Usuario dados, HttpServletRequest request) {
        try {
            String token = authService.login(dados.getLogin(), dados.getSenha());
            Usuario usuario = authService.buscarPorToken(token);

            Map<String, Object> resposta = new LinkedHashMap<>();
            resposta.put("token", token);
            resposta.put("nome", usuario.getNome());
            resposta.put("perfil", usuario.getPerfil());
            return resposta;
        } catch (ResponseStatusException e) {
            throw e;
        }
    }

    @PostMapping("/logout")
    public void logout(@RequestHeader("Authorization") String token) {
        authService.logout(token.replace("Bearer ", ""));
    }
}
