package com.anderson.streamingusers.controller;

import com.anderson.streamingusers.dto.CadastroUsuarioRequest;
import com.anderson.streamingusers.dto.PlanoRequest;
import com.anderson.streamingusers.dto.UsuarioResponse;
import com.anderson.streamingusers.entity.Usuario;
import com.anderson.streamingusers.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse cadastrar(@RequestBody @Valid CadastroUsuarioRequest request) {
        Usuario usuario = usuarioService.cadastrar(request);
        return UsuarioResponse.fromEntity(usuario);
    }

    @PatchMapping("/{id}/plano")
    public UsuarioResponse escolherPlano(@PathVariable Long id, @RequestBody @Valid PlanoRequest request) {
        Usuario usuario = usuarioService.escolherPlano(id, request.plano());
        return UsuarioResponse.fromEntity(usuario);
    }
}
