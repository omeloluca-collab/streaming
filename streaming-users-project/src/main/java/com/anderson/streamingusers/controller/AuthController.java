package com.anderson.streamingusers.controller;

import com.anderson.streamingusers.dto.LoginRequest;
import com.anderson.streamingusers.dto.MensagemResponse;
import com.anderson.streamingusers.dto.UsuarioResponse;
import com.anderson.streamingusers.entity.Usuario;
import com.anderson.streamingusers.service.AuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public UsuarioResponse login(@RequestBody @Valid LoginRequest request, HttpSession session) {
        Usuario usuario = authService.login(request, session);
        return UsuarioResponse.fromEntity(usuario);
    }

    @PostMapping("/logout")
    public MensagemResponse logout(HttpSession session) {
        authService.logout(session);
        return new MensagemResponse("Logout realizado com sucesso.");
    }

    @GetMapping("/me")
    public UsuarioResponse me(HttpSession session) {
        Usuario usuario = authService.getUsuarioLogado(session);
        return UsuarioResponse.fromEntity(usuario);
    }
}
