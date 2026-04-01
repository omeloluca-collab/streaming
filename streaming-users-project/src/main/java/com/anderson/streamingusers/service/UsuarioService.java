package com.anderson.streamingusers.service;

import com.anderson.streamingusers.dto.CadastroUsuarioRequest;
import com.anderson.streamingusers.entity.Plano;
import com.anderson.streamingusers.entity.TipoConta;
import com.anderson.streamingusers.entity.Usuario;
import com.anderson.streamingusers.exception.RegraNegocioException;
import com.anderson.streamingusers.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario cadastrar(CadastroUsuarioRequest request) {
        if (usuarioRepository.existsByEmail(request.email())) {
            throw new RegraNegocioException("Email já cadastrado.");
        }

        Usuario usuario = new Usuario();
        usuario.setNome(request.nome());
        usuario.setEmail(request.email());
        usuario.setSenha(passwordEncoder.encode(request.senha()));
        usuario.setIdade(request.idade());
        usuario.setTipoConta(request.tipoConta());
        usuario.setPlano(null);
        usuario.setCriadoEm(LocalDateTime.now());

        return usuarioRepository.save(usuario);
    }

    public Usuario escolherPlano(Long usuarioId, Plano plano) {
        Usuario usuario = buscarPorId(usuarioId);

        if (usuario.getTipoConta() != TipoConta.ASSINANTE) {
            throw new RegraNegocioException("Somente assinantes podem escolher ou migrar planos.");
        }

        usuario.setPlano(plano);
        return usuarioRepository.save(usuario);
    }

    public Usuario buscarPorId(Long usuarioId) {
        return usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RegraNegocioException("Usuário não encontrado."));
    }
}
