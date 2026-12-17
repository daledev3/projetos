package com.example.dv.planeja_api.dominio.lancamento;

import com.example.dv.planeja_api.common.validation.CampoInvalido;
import com.example.dv.planeja_api.common.validation.ValidationResult;
import com.example.dv.planeja_api.dominio.cartao.model.CartaoEntity;
import com.example.dv.planeja_api.dominio.categoria.model.CategoriaEntity;
import com.example.dv.planeja_api.dominio.lancamento.dto.LancamentoForm;
import com.example.dv.planeja_api.dominio.lancamento.model.TipoLancamento;
import org.springframework.stereotype.Component;

@Component
public class LancamentoValidator {

    ValidationResult validar(LancamentoForm form, CategoriaEntity categoria, CartaoEntity cartao) {

        var result = ValidationResult.novo();

        if(categoria == null) {
            result.add(new CampoInvalido("categoriaId", "Categoria nao encontrada"));
        } else if(Boolean.FALSE.equals(categoria.getAtivo())) {
            result.add(new CampoInvalido("categoriaId", "Categoria inativa"));
        }

        if(form.tipo() == TipoLancamento.RECEITA && cartao != null) {
            result.add(new CampoInvalido("cartaoId", "Lancamento do tipo receita nao aceita cartao"));
        }

        if(form.tipo() == TipoLancamento.DESPESA && cartao != null) {
            if(cartao == null) {
                result.add(new CampoInvalido("cartaoId", "Cartao nao encontrado"));
            } else if(Boolean.FALSE.equals(cartao.getAtivo())) {
                result.add(new CampoInvalido("categoriaId", "Cartao inativo"));
            }

        }

        return result;
    }
}
