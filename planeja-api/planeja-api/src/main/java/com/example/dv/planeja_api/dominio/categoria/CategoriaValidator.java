package com.example.dv.planeja_api.dominio.categoria;

import com.example.dv.planeja_api.common.validation.CampoInvalido;
import com.example.dv.planeja_api.common.validation.ValidationResult;
import com.example.dv.planeja_api.dominio.categoria.dto.CategoriaForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CategoriaValidator {

    @Autowired
    private CategoriaRepository categoriaRepository;

    ValidationResult validar(CategoriaForm categoriaForm) {
    var result = ValidationResult.novo();

    boolean existeCategoriaCadastrada = categoriaRepository.existsByNome(categoriaForm.nome());

            if(existeCategoriaCadastrada) {
                result.add(new CampoInvalido("nome", "existe uma categoria cadastrada com esse nome"));
            }

            return result;
    }
}
