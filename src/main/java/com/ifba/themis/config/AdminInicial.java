package com.ifba.themis.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.ifba.themis.model.Perfil;
import com.ifba.themis.model.Usuario;
import com.ifba.themis.repository.UsuarioRepository;

// Cria o primeiro usuário (administrador) quando o banco ainda não tem nenhum.
// Sem ele ninguém consegue logar, e só o administrador cadastra os outros usuários.
@Component
public class AdminInicial implements CommandLineRunner {

    @Autowired
    private UsuarioRepository repository;

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        // senha padrão: admin123 
        String senha = System.getenv().getOrDefault("THEMIS_ADMIN_SENHA", "admin123");

        Usuario admin = new Usuario();
        admin.setNome("Administrador");
        admin.setLogin("admin");
        admin.setSenha(new BCryptPasswordEncoder().encode(senha));
        admin.setPerfil(Perfil.ADMINISTRADOR);
        repository.save(admin);
        System.out.println("Usuário administrador criado: login 'admin'.");
    }
}
