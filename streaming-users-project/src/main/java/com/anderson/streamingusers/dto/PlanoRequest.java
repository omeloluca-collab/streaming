package com.anderson.streamingusers.dto;

import com.anderson.streamingusers.entity.Plano;
import jakarta.validation.constraints.NotNull;

public record PlanoRequest(@NotNull Plano plano) {
}
