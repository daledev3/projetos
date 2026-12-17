package com.example.dv.planeja_api.dominio.cartao.dto;

import com.example.dv.planeja_api.dominio.cartao.model.BandeiraCartao;

import java.time.LocalDateTime;

public record CartaoDetalhes(String id, String nome, BandeiraCartao bandeiraCartao, LocalDateTime dataCadastro, Boolean ativo) {
}
