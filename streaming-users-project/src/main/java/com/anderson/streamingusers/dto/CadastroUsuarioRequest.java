package com.anderson.streamingusers.dto;

import com.anderson.streamingusers.entity.TipoConta;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CadastroUsuarioRequest(
        @NotBlank String nome,
        @Email @NotBlank String email,
        @NotBlank String senha,
        @NotNull @Min(0) Integer idade,
        @NotNull TipoConta tipoConta
) {
}
