package com.example.dv.planeja_api.dominio.dashboard.dto;

import java.math.BigDecimal;
import java.util.List;

public record Dashboard(
        String mes,
        ResumoFinanceiro resumo,
        List<DespesaCategoriaResumo> despesasPorCategoria
) {
}
