package com.anderson.streamingusers.service;

import com.anderson.streamingusers.dto.CadastroUsuarioRequest;
import com.anderson.streamingusers.entity.Plano;
import com.anderson.streamingusers.entity.TipoConta;
import com.anderson.streamingusers.entity.Usuario;
import com.anderson.streamingusers.exception.RegraNegocioException;
import com.anderson.streamingusers.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    void deveCadastrarUsuarioComSenhaCriptografada() {
        CadastroUsuarioRequest request = new CadastroUsuarioRequest(
                "Anderson",
                "anderson@email.com",
                "123456",
                20,
                TipoConta.ASSINANTE
        );

        when(usuarioRepository.existsByEmail(request.email())).thenReturn(false);
        when(passwordEncoder.encode(request.senha())).thenReturn("senha-criptografada");
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> {
            Usuario usuario = invocation.getArgument(0);
            usuario.setId(1L);
            return usuario;
        });

        Usuario usuario = usuarioService.cadastrar(request);

        assertEquals("senha-criptografada", usuario.getSenha());
        assertNull(usuario.getPlano());
        assertEquals(TipoConta.ASSINANTE, usuario.getTipoConta());
        verify(usuarioRepository).save(any(Usuario.class));
    }

    @Test
    void naoDeveCadastrarUsuarioComEmailDuplicado() {
        CadastroUsuarioRequest request = new CadastroUsuarioRequest(
                "Anderson",
                "anderson@email.com",
                "123456",
                20,
                TipoConta.ASSINANTE
        );

        when(usuarioRepository.existsByEmail(request.email())).thenReturn(true);

        assertThrows(RegraNegocioException.class, () -> usuarioService.cadastrar(request));
    }

    @Test
    void somenteAssinantePodeEscolherPlano() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setTipoConta(TipoConta.NAO_ASSINANTE);

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        assertThrows(RegraNegocioException.class, () -> usuarioService.escolherPlano(1L, Plano.PREMIUM));
    }
}
