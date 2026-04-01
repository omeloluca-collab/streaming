package com.anderson.streamingusers.service;

import com.anderson.streamingusers.dto.CadastroConteudoRequest;
import com.anderson.streamingusers.entity.Conteudo;
import com.anderson.streamingusers.exception.RegraNegocioException;
import com.anderson.streamingusers.repository.ConteudoRepository;
import org.springframework.stereotype.Service;

@Service
public class ConteudoService {

    private final ConteudoRepository conteudoRepository;

    public ConteudoService(ConteudoRepository conteudoRepository) {
        this.conteudoRepository = conteudoRepository;
    }

    public Conteudo cadastrar(CadastroConteudoRequest request) {
        Conteudo conteudo = new Conteudo();
        conteudo.setTitulo(request.titulo());
        conteudo.setClassificacaoEtaria(request.classificacaoEtaria());
        conteudo.setPlanoMinimo(request.planoMinimo());
        return conteudoRepository.save(conteudo);
    }

    public Conteudo buscarPorId(Long conteudoId) {
        return conteudoRepository.findById(conteudoId)
                .orElseThrow(() -> new RegraNegocioException("Conteúdo não encontrado."));
    }
}
