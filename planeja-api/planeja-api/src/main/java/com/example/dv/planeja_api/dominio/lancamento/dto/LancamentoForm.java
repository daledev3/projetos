package com.example.dv.planeja_api.dominio.lancamento.dto;

import com.example.dv.planeja_api.dominio.lancamento.model.TipoLancamento;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record LancamentoForm(
        @NotNull UUID categoriaId,
        @NotBlank String descricao,
        @NotNull @DecimalMin(value = "0.01", message = "Valor deve ser maior que zero") BigDecimal valor,
        @NotNull String data,
        @NotNull TipoLancamento tipo,
        UUID cartaoId
) {
}
