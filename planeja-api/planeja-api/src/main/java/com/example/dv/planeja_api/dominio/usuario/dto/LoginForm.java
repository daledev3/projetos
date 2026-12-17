package com.example.dv.planeja_api.dominio.usuario.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginForm(
        @NotBlank String login,
        @NotBlank String senha) {
}
