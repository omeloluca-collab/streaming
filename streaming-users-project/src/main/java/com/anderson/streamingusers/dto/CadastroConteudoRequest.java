package com.anderson.streamingusers.dto;

import com.anderson.streamingusers.entity.ClassificacaoEtaria;
import com.anderson.streamingusers.entity.Plano;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CadastroConteudoRequest(
        @NotBlank String titulo,
        @NotNull ClassificacaoEtaria classificacaoEtaria,
        Plano planoMinimo
) {
}
