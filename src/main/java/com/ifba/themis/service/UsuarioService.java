package com.ifba.themis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ifba.themis.model.Usuario;
import com.ifba.themis.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public List<Usuario> listar() {
        return repository.findAll();
    }

    public Usuario buscar(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado"));
    }

    public Usuario salvar(Usuario usuario) {
        if (usuario.getSenha() == null || usuario.getSenha().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe a senha");
        }
        if (usuario.getPerfil() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe o perfil (USUARIO ou ADMINISTRADOR)");
        }
        if (repository.findByLogin(usuario.getLogin()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Login já existe");
        }
        usuario.setSenha(encoder.encode(usuario.getSenha()));
        return repository.save(usuario);
    }

    public Usuario atualizar(int id, Usuario novo) {
        Usuario usuario = buscar(id);
        usuario.setNome(novo.getNome());
        usuario.setLogin(novo.getLogin());
        if (novo.getPerfil() != null) {
            usuario.setPerfil(novo.getPerfil());
        }
        if (novo.getSenha() != null && !novo.getSenha().isBlank()) {
            usuario.setSenha(encoder.encode(novo.getSenha()));
        }
        return repository.save(usuario);
    }

    public void deletar(int id) {
        repository.deleteById(id);
    }
}
