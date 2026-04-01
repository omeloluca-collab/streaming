package com.anderson.streamingusers.dto;

import com.anderson.streamingusers.entity.ClassificacaoEtaria;
import com.anderson.streamingusers.entity.Conteudo;
import com.anderson.streamingusers.entity.Plano;

public record ConteudoResponse(
        Long id,
        String titulo,
        ClassificacaoEtaria classificacaoEtaria,
        Plano planoMinimo
) {
    public static ConteudoResponse fromEntity(Conteudo conteudo) {
        return new ConteudoResponse(
                conteudo.getId(),
                conteudo.getTitulo(),
                conteudo.getClassificacaoEtaria(),
                conteudo.getPlanoMinimo()
        );
    }
}
