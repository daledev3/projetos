package com.example.dv.planeja_api.dominio.usuario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioCadastroForm(
        @NotBlank String nome,
        @NotBlank String login,
        @NotBlank @Size(min = 6, message = "a senha deve ter pelo menos 6 caracteres") String senha
) {
}
