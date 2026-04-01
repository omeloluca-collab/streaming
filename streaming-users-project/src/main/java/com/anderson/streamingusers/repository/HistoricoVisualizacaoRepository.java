package com.anderson.streamingusers.repository;

import com.anderson.streamingusers.entity.HistoricoVisualizacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistoricoVisualizacaoRepository extends JpaRepository<HistoricoVisualizacao, Long> {
    List<HistoricoVisualizacao> findByUsuarioIdOrderByVisualizadoEmDesc(Long usuarioId);
}
