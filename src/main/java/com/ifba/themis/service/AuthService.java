package com.ifba.themis.service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ifba.themis.model.Usuario;
import com.ifba.themis.repository.UsuarioRepository;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // Quem está logado: token -> usuário. Fica na memória (se reiniciar o servidor, todos precisam logar de novo).
    private Map<String, Sessao> sessoes = new ConcurrentHashMap<>();

    private record Sessao(Usuario usuario, LocalDateTime expira) {
    }

    // Confere login e senha e devolve um token. O front envia esse token no cabeçalho Authorization.
    public String login(String login, String senha) {
        Usuario usuario = null;
        if (login != null && senha != null) {
            usuario = usuarioRepository.findByLogin(login).orElse(null);
        }
        if (usuario == null || !encoder.matches(senha, usuario.getSenha())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Login ou senha inválidos");
        }
        String token = UUID.randomUUID().toString();
        sessoes.put(token, new Sessao(usuario, LocalDateTime.now().plusHours(8)));
        return token;
    }

    // Devolve o usuário do token, ou null se o token não existe ou expirou
    public Usuario buscarPorToken(String token) {
        if (token == null) {
            return null;
        }
        Sessao sessao = sessoes.get(token);
        if (sessao == null) {
            return null;
        }
        if (sessao.expira().isBefore(LocalDateTime.now())) {
            sessoes.remove(token);
            return null;
        }
        return sessao.usuario();
    }

    public void logout(String token) {
        if (token != null) {
            sessoes.remove(token);
        }
    }
}
