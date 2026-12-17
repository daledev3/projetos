package com.example.dv.planeja_api.dominio.cartao.dto;

import com.example.dv.planeja_api.dominio.cartao.model.BandeiraCartao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CartaoForm(
        @NotBlank(message = "Campo obrigatorio") String nome, @NotNull(message = "Campo obrigatorio")  BandeiraCartao bandeiraCartao) {
}
