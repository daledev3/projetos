package com.example.dv.planeja_api.dominio.lancamento;

import com.example.dv.planeja_api.common.exceptions.RegistroNaoEncontradoException;
import com.example.dv.planeja_api.common.exceptions.ValidationException;
import com.example.dv.planeja_api.dominio.cartao.CartaoRepository;
import com.example.dv.planeja_api.dominio.cartao.model.CartaoEntity;
import com.example.dv.planeja_api.dominio.categoria.CategoriaRepository;
import com.example.dv.planeja_api.dominio.categoria.model.CategoriaEntity;
import com.example.dv.planeja_api.dominio.lancamento.dto.LancamentoDetalhes;
import com.example.dv.planeja_api.dominio.lancamento.dto.LancamentoForm;
import com.example.dv.planeja_api.dominio.lancamento.mapper.LancamentoMapper;
import com.example.dv.planeja_api.dominio.lancamento.model.LancamentoEntity;
import com.example.dv.planeja_api.dominio.lancamento.model.TipoLancamento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.UUID;

import static com.example.dv.planeja_api.dominio.lancamento.LancamentoSpecs.*;

@Service
public class LancamentoService {

    @Autowired
    CategoriaRepository categoriaRepository;

    @Autowired
    CartaoRepository cartaoRepository;

    @Autowired
    LancamentoRepository lancamentoRepository;

    @Autowired
    LancamentoValidator lancamentoValidator;

    @Autowired
    LancamentoMapper lancamentoMapper;


    LancamentoDetalhes criar(LancamentoForm lancamentoForm) {

        CategoriaEntity categoria = categoriaRepository.findById(lancamentoForm.categoriaId()).orElse(null);

        CartaoEntity cartao = null;

        if(lancamentoForm.cartaoId() != null) {
            cartaoRepository.findById(lancamentoForm.cartaoId()).orElse(null);
        }

        var result = lancamentoValidator.validar(lancamentoForm, categoria, cartao);

        if(result.isInvalido()) {
            throw new ValidationException(result.getCampoInvalidos());
        }

        LancamentoEntity entity = lancamentoMapper.toEntity(lancamentoForm, categoria, cartao);
        lancamentoRepository.save(entity);

        return lancamentoMapper.toDetalhes(entity);
    }

    public Page<LancamentoDetalhes> listar(PageRequest pageRequest, YearMonth mes, TipoLancamento tipo, UUID categoriaId) {

        Specification<LancamentoEntity> spec = Specification.unrestricted();

        if(tipo != null) {
            spec = spec.and(tipoEqual(tipo));
        }

        if(categoriaId != null) {
            spec = spec.and(categoriaEqual(categoriaId));
        }

        if(mes != null) {
            spec = spec.and(mesEqual(mes));
        }

        var resultado = lancamentoRepository.findAll(spec, pageRequest);

        return resultado.map(lancamentoMapper::toDetalhes);
    }

    public void deletar(UUID id) {
       var lancamento = lancamentoRepository.findById(id).orElseThrow(RegistroNaoEncontradoException::new);

        lancamentoRepository.delete(lancamento);
    }
}
