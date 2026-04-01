package com.anderson.streamingusers.controller;

import com.anderson.streamingusers.dto.CadastroConteudoRequest;
import com.anderson.streamingusers.dto.ConteudoResponse;
import com.anderson.streamingusers.entity.Conteudo;
import com.anderson.streamingusers.service.ConteudoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/conteudos")
public class ConteudoController {

    private final ConteudoService conteudoService;

    public ConteudoController(ConteudoService conteudoService) {
        this.conteudoService = conteudoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ConteudoResponse cadastrar(@RequestBody @Valid CadastroConteudoRequest request) {
        Conteudo conteudo = conteudoService.cadastrar(request);
        return ConteudoResponse.fromEntity(conteudo);
    }
}
