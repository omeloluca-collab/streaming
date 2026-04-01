package com.anderson.streamingusers.service;

import com.anderson.streamingusers.entity.Conteudo;
import com.anderson.streamingusers.entity.HistoricoVisualizacao;
import com.anderson.streamingusers.entity.TipoConta;
import com.anderson.streamingusers.entity.Usuario;
import com.anderson.streamingusers.exception.RegraNegocioException;
import com.anderson.streamingusers.repository.HistoricoVisualizacaoRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StreamingService {

    private final AuthService authService;
    private final ConteudoService conteudoService;
    private final HistoricoVisualizacaoRepository historicoRepository;

    public StreamingService(AuthService authService,
                            ConteudoService conteudoService,
                            HistoricoVisualizacaoRepository historicoRepository) {
        this.authService = authService;
        this.conteudoService = conteudoService;
        this.historicoRepository = historicoRepository;
    }

    public HistoricoVisualizacao assistir(Long conteudoId, HttpSession session) {
        Usuario usuario = authService.getUsuarioLogado(session);
        Conteudo conteudo = conteudoService.buscarPorId(conteudoId);

        validarIdade(usuario, conteudo);
        validarPlano(usuario, conteudo);

        HistoricoVisualizacao historico = new HistoricoVisualizacao();
        historico.setUsuario(usuario);
        historico.setConteudo(conteudo);
        historico.setVisualizadoEm(LocalDateTime.now());

        return historicoRepository.save(historico);
    }

    public List<HistoricoVisualizacao> listarHistorico(HttpSession session) {
        Usuario usuario = authService.getUsuarioLogado(session);
        return historicoRepository.findByUsuarioIdOrderByVisualizadoEmDesc(usuario.getId());
    }

    private void validarIdade(Usuario usuario, Conteudo conteudo) {
        if (usuario.getIdade() < conteudo.getClassificacaoEtaria().getIdadeMinima()) {
            throw new RegraNegocioException("Usuário não possui idade permitida para este conteúdo.");
        }
    }

    private void validarPlano(Usuario usuario, Conteudo conteudo) {
        if (conteudo.getPlanoMinimo() == null) {
            return;
        }

        if (usuario.getTipoConta() != TipoConta.ASSINANTE || usuario.getPlano() == null) {
            throw new RegraNegocioException("Este conteúdo exige um plano de assinatura.");
        }

        if (!usuario.getPlano().atende(conteudo.getPlanoMinimo())) {
            throw new RegraNegocioException("O plano do usuário não permite acessar este conteúdo.");
        }
    }
}
