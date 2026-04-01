package com.anderson.streamingusers.controller;

import com.anderson.streamingusers.dto.HistoricoResponse;
import com.anderson.streamingusers.dto.MensagemResponse;
import com.anderson.streamingusers.entity.HistoricoVisualizacao;
import com.anderson.streamingusers.service.StreamingService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/streaming")
public class StreamingController {

    private final StreamingService streamingService;

    public StreamingController(StreamingService streamingService) {
        this.streamingService = streamingService;
    }

    @PostMapping("/assistir/{conteudoId}")
    public MensagemResponse assistir(@PathVariable Long conteudoId, HttpSession session) {
        streamingService.assistir(conteudoId, session);
        return new MensagemResponse("Visualização registrada com sucesso.");
    }

    @GetMapping("/historico")
    public List<HistoricoResponse> listarHistorico(HttpSession session) {
        List<HistoricoVisualizacao> historico = streamingService.listarHistorico(session);
        return historico.stream().map(HistoricoResponse::fromEntity).toList();
    }
}
