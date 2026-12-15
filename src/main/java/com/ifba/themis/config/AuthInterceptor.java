package com.ifba.themis.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.ifba.themis.model.Perfil;
import com.ifba.themis.model.Usuario;
import com.ifba.themis.service.AuthService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private AuthService authService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String metodo = request.getMethod();
        String caminho = request.getRequestURI();

        if (metodo.equals("OPTIONS")) {
            return true;
        }

        String token = request.getHeader("Authorization");
        if (token != null) {
            token = token.replace("Bearer ", "");
        }

        Usuario usuario = authService.buscarPorToken(token);
        if (usuario == null) {
            response.sendError(401, "Faça login");
            return false;
        }

        boolean permitido = temPermissao(usuario.getPerfil(), metodo, caminho);
        if (!permitido) {
            response.sendError(403, "Seu perfil não tem permissão para isso");
            return false;
        }
        return true;
    }

    // USUARIO       -> utiliza o sistema, consulta logs, mas não gerencia usuários.
    // ADMINISTRADOR -> acesso completo.
    private boolean temPermissao(Perfil perfil, String metodo, String caminho) {

        if (perfil == Perfil.ADMINISTRADOR) {
            return true;
        }

        if (caminho.startsWith("/usuarios")) {
            return false;
        }

        return true;
    }
}
