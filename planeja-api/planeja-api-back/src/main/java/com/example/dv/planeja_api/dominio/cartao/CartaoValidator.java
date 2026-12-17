package com.example.dv.planeja_api.dominio.cartao;

import com.example.dv.planeja_api.common.validation.CampoInvalido;
import com.example.dv.planeja_api.common.validation.ValidationResult;
import com.example.dv.planeja_api.dominio.cartao.dto.CartaoForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CartaoValidator {

    @Autowired
    CartaoRepository cartaoRepository;

    public ValidationResult validar(CartaoForm cartaoForm, UUID id) {
        var result = ValidationResult.novo();

        var isListaNaoVazia = !cartaoRepository.findByNomeAndNotId(cartaoForm.nome(), id).isEmpty();
        if (isListaNaoVazia ) {
            result.add(new CampoInvalido("nome", "já cadastrado"));
        }

        return result;
    }
}
