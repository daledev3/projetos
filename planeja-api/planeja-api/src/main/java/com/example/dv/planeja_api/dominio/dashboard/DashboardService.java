package com.example.dv.planeja_api.dominio.dashboard;

import com.example.dv.planeja_api.dominio.dashboard.dto.Dashboard;
import com.example.dv.planeja_api.dominio.dashboard.dto.DespesaCategoriaResumo;
import com.example.dv.planeja_api.dominio.dashboard.dto.ResumoFinanceiro;
import com.example.dv.planeja_api.dominio.lancamento.LancamentoRepository;
import com.example.dv.planeja_api.dominio.lancamento.model.TipoLancamento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class DashboardService {

    @Autowired
    LancamentoRepository lancamentoRepository;

    public Dashboard obterDashboardMesAtual() {
        YearMonth mesAtual = YearMonth.now();
        LocalDate primeiroDiaMes = mesAtual.atDay(1);
        LocalDate ultimoDiaMes = mesAtual.atEndOfMonth();

        BigDecimal receitas = lancamentoRepository.somaPorTipoNoPeriodo(TipoLancamento.RECEITA, primeiroDiaMes, ultimoDiaMes);
        BigDecimal despesas = lancamentoRepository.somaPorTipoNoPeriodo(TipoLancamento.DESPESA, primeiroDiaMes, ultimoDiaMes);
        BigDecimal saldo = receitas.subtract(despesas);

        ResumoFinanceiro resumoFinanceiro = new ResumoFinanceiro(receitas, despesas, saldo);

        List<DespesaCategoriaResumo> despesasPorCategoria = lancamentoRepository.somaPorCategoriaNoPeriodo(TipoLancamento.DESPESA, primeiroDiaMes, ultimoDiaMes)
                .stream().map(resultado -> new DespesaCategoriaResumo((String) resultado[0], (BigDecimal) resultado[1])).toList();




        return new Dashboard(mesAtual.toString(), resumoFinanceiro, despesasPorCategoria);
    }
}
