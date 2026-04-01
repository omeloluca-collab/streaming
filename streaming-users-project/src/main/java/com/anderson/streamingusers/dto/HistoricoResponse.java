package com.anderson.streamingusers.dto;

import com.anderson.streamingusers.entity.HistoricoVisualizacao;

import java.time.LocalDateTime;

public record HistoricoResponse(
        Long id,
        String tituloConteudo,
        LocalDateTime visualizadoEm
) {
    public static HistoricoResponse fromEntity(HistoricoVisualizacao historico) {
        return new HistoricoResponse(
                historico.getId(),
                historico.getConteudo().getTitulo(),
                historico.getVisualizadoEm()
        );
    }
}
