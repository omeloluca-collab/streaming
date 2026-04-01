package com.anderson.streamingusers.service;

import com.anderson.streamingusers.dto.LoginRequest;
import com.anderson.streamingusers.entity.Usuario;
import com.anderson.streamingusers.exception.NaoAutenticadoException;
import com.anderson.streamingusers.exception.RegraNegocioException;
import com.anderson.streamingusers.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private HttpSession session;

    @InjectMocks
    private AuthService authService;

    @Test
    void deveRealizarLoginComCredenciaisValidas() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setEmail("teste@email.com");
        usuario.setSenha("senha-criptografada");

        LoginRequest request = new LoginRequest("teste@email.com", "123456");

        when(usuarioRepository.findByEmail(request.email())).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches(request.senha(), usuario.getSenha())).thenReturn(true);

        Usuario autenticado = authService.login(request, session);

        assertEquals(1L, autenticado.getId());
        verify(session).setAttribute(AuthService.SESSION_USER_ID, 1L);
    }

    @Test
    void naoDeveLogarComSenhaInvalida() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setEmail("teste@email.com");
        usuario.setSenha("senha-criptografada");

        LoginRequest request = new LoginRequest("teste@email.com", "senha-errada");

        when(usuarioRepository.findByEmail(request.email())).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches(request.senha(), usuario.getSenha())).thenReturn(false);

        assertThrows(RegraNegocioException.class, () -> authService.login(request, session));
    }

    @Test
    void deveFalharAoBuscarUsuarioSemSessao() {
        when(session.getAttribute(AuthService.SESSION_USER_ID)).thenReturn(null);

        assertThrows(NaoAutenticadoException.class, () -> authService.getUsuarioLogado(session));
    }
}
