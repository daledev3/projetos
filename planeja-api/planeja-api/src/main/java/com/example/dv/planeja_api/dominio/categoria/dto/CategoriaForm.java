package com.example.dv.planeja_api.dominio.categoria.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaForm(@NotBlank(message="campo obrigatorio") String nome) {
}
