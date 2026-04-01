package com.anderson.streamingusers.service;

import com.anderson.streamingusers.dto.LoginRequest;
import com.anderson.streamingusers.entity.Usuario;
import com.anderson.streamingusers.exception.NaoAutenticadoException;
import com.anderson.streamingusers.exception.RegraNegocioException;
import com.anderson.streamingusers.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    public static final String SESSION_USER_ID = "SESSION_USER_ID";

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario login(LoginRequest request, HttpSession session) {
        Usuario usuario = usuarioRepository.findByEmail(request.email())
                .orElseThrow(() -> new RegraNegocioException("Credenciais inválidas."));

        if (!passwordEncoder.matches(request.senha(), usuario.getSenha())) {
            throw new RegraNegocioException("Credenciais inválidas.");
        }

        session.setAttribute(SESSION_USER_ID, usuario.getId());
        return usuario;
    }

    public void logout(HttpSession session) {
        session.invalidate();
    }

    public Usuario getUsuarioLogado(HttpSession session) {
        Object userId = session.getAttribute(SESSION_USER_ID);
        if (!(userId instanceof Long id)) {
            throw new NaoAutenticadoException("Usuário não autenticado.");
        }

        return usuarioRepository.findById(id)
                .orElseThrow(() -> new NaoAutenticadoException("Sessão inválida."));
    }
}
