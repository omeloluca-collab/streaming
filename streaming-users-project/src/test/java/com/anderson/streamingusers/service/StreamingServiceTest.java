package com.anderson.streamingusers.service;

import com.anderson.streamingusers.entity.ClassificacaoEtaria;
import com.anderson.streamingusers.entity.Conteudo;
import com.anderson.streamingusers.entity.HistoricoVisualizacao;
import com.anderson.streamingusers.entity.Plano;
import com.anderson.streamingusers.entity.TipoConta;
import com.anderson.streamingusers.entity.Usuario;
import com.anderson.streamingusers.exception.RegraNegocioException;
import com.anderson.streamingusers.repository.HistoricoVisualizacaoRepository;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StreamingServiceTest {

    @Mock
    private AuthService authService;

    @Mock
    private ConteudoService conteudoService;

    @Mock
    private HistoricoVisualizacaoRepository historicoRepository;

    @Mock
    private HttpSession session;

    @InjectMocks
    private StreamingService streamingService;

    @Test
    void naoDevePermitirConteudoAdultoParaMenorDeIdade() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setIdade(15);
        usuario.setTipoConta(TipoConta.ASSINANTE);
        usuario.setPlano(Plano.PREMIUM);

        Conteudo conteudo = new Conteudo();
        conteudo.setId(10L);
        conteudo.setClassificacaoEtaria(ClassificacaoEtaria.DEZOITO);
        conteudo.setPlanoMinimo(Plano.PREMIUM);

        when(authService.getUsuarioLogado(session)).thenReturn(usuario);
        when(conteudoService.buscarPorId(10L)).thenReturn(conteudo);

        assertThrows(RegraNegocioException.class, () -> streamingService.assistir(10L, session));
    }

    @Test
    void deveRegistrarVisualizacaoMesmoQuandoConteudoForRepetido() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setIdade(25);
        usuario.setTipoConta(TipoConta.ASSINANTE);
        usuario.setPlano(Plano.PREMIUM);

        Conteudo conteudo = new Conteudo();
        conteudo.setId(10L);
        conteudo.setTitulo("Filme X");
        conteudo.setClassificacaoEtaria(ClassificacaoEtaria.LIVRE);
        conteudo.setPlanoMinimo(Plano.BASICO);

        when(authService.getUsuarioLogado(session)).thenReturn(usuario);
        when(conteudoService.buscarPorId(10L)).thenReturn(conteudo);
        when(historicoRepository.save(any(HistoricoVisualizacao.class))).thenAnswer(invocation -> invocation.getArgument(0));

        streamingService.assistir(10L, session);
        streamingService.assistir(10L, session);

        verify(historicoRepository, times(2)).save(any(HistoricoVisualizacao.class));
    }

    @Test
    void naoDevePermitirAcessoQuandoPlanoNaoForSuficiente() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setIdade(25);
        usuario.setTipoConta(TipoConta.ASSINANTE);
        usuario.setPlano(Plano.BASICO);

        Conteudo conteudo = new Conteudo();
        conteudo.setId(10L);
        conteudo.setClassificacaoEtaria(ClassificacaoEtaria.LIVRE);
        conteudo.setPlanoMinimo(Plano.PREMIUM);

        when(authService.getUsuarioLogado(session)).thenReturn(usuario);
        when(conteudoService.buscarPorId(10L)).thenReturn(conteudo);

        assertThrows(RegraNegocioException.class, () -> streamingService.assistir(10L, session));
    }

    @Test
    void deveListarHistoricoDoUsuarioLogado() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);

        when(authService.getUsuarioLogado(session)).thenReturn(usuario);
        when(historicoRepository.findByUsuarioIdOrderByVisualizadoEmDesc(1L)).thenReturn(List.of(new HistoricoVisualizacao()));

        List<HistoricoVisualizacao> historico = streamingService.listarHistorico(session);

        assertEquals(1, historico.size());
    }
}
