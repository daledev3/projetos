package com.example.dv.planeja_api.dominio.categoria;

import com.example.dv.planeja_api.common.exceptions.RegistroNaoEncontradoException;
import com.example.dv.planeja_api.common.exceptions.ValidationException;
import com.example.dv.planeja_api.common.validation.ValidationResult;
import com.example.dv.planeja_api.dominio.categoria.dto.CategoriaDetalhes;
import com.example.dv.planeja_api.dominio.categoria.dto.CategoriaForm;
import com.example.dv.planeja_api.dominio.categoria.mapper.CategoriaMapper;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private CategoriaMapper categoriaMapper;

    @Autowired
    private CategoriaValidator categoriaValidator;



    public CategoriaDetalhes criar(CategoriaForm categoriaForm) {
        var result = categoriaValidator.validar(categoriaForm);

        if (result.isInvalido()) {
            throw new ValidationException(result.getCampoInvalidos());
        }

        var entity = categoriaMapper.toEntity(categoriaForm);
        categoriaRepository.save(entity);

        return categoriaMapper.toDetalhes(entity);

    }

    public Page<CategoriaDetalhes> listar(PageRequest pageRequest) {
        return categoriaRepository.findAll(pageRequest).map(categoriaMapper::toDetalhes);
    }

    @Transactional
    public void mudarStatus(UUID id) {
        var categoria = categoriaRepository.findById(id).orElseThrow(RegistroNaoEncontradoException::new);

        categoria.setAtivo(!categoria.getAtivo());

        //opcional
        //cartaoRepository.save(cartao);
    }

    public List<CategoriaDetalhes> listarCategoriasAtivas() {
        return categoriaRepository.findByAtivoTrue().stream().map(categoriaMapper::toDetalhes).toList();
    }

    public List<CategoriaDetalhes> listarTodasCategorias() {
        return categoriaRepository.findAll(Sort.by("nome")).stream().map(categoriaMapper::toDetalhes).toList();
    }
}
