package com.anderson.streamingusers.dto;

import com.anderson.streamingusers.entity.Plano;
import com.anderson.streamingusers.entity.TipoConta;
import com.anderson.streamingusers.entity.Usuario;

public record UsuarioResponse(
        Long id,
        String nome,
        String email,
        Integer idade,
        TipoConta tipoConta,
        Plano plano
) {
    public static UsuarioResponse fromEntity(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getIdade(),
                usuario.getTipoConta(),
                usuario.getPlano()
        );
    }
}
