package com.example.dv.planeja_api.dominio.cartao;

import com.example.dv.planeja_api.common.exceptions.RegistroNaoEncontradoException;
import com.example.dv.planeja_api.common.exceptions.ValidationException;
import com.example.dv.planeja_api.common.validation.ValidationResult;
import com.example.dv.planeja_api.dominio.cartao.dto.CartaoDetalhes;
import com.example.dv.planeja_api.dominio.cartao.dto.CartaoForm;
import com.example.dv.planeja_api.dominio.cartao.mapper.CartaoMapper;
import com.example.dv.planeja_api.dominio.cartao.model.CartaoEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CartaoService {

    @Autowired
    CartaoRepository cartaoRepository;

    @Autowired
    CartaoMapper cartaoMapper;

    @Autowired
    CartaoValidator cartaoValidator;

    @Autowired
    CartaoMapper mapper;

    public CartaoDetalhes criar(CartaoForm cartaoForm) {
        var result = cartaoValidator.validar(cartaoForm, null);

        if(result.isInvalido()) {
            throw new ValidationException(result.getCampoInvalidos());
        }

        CartaoEntity cartaoEntity =  cartaoMapper.toEntity(cartaoForm);
        cartaoRepository.save(cartaoEntity);
        return cartaoMapper.toDetalhes(cartaoEntity);
    }

    public CartaoDetalhes obterDetalhes(UUID id) {
       return cartaoRepository
                .findById(id)
                .map(cartaoMapper::toDetalhes)
                .orElseThrow(() -> new RegistroNaoEncontradoException());
    }

    @Transactional
    public void atualizarDetalhes(UUID id, CartaoForm dadosAtualizacao) {
        var entity = cartaoRepository
                .findById(id)
                .orElseThrow(() -> new RegistroNaoEncontradoException());

        var result = cartaoValidator.validar(dadosAtualizacao, id);

        if(result.isInvalido()) {
            throw new ValidationException(result.getCampoInvalidos());
        }

        mapper.update(entity, dadosAtualizacao);

    }

    public Page<CartaoDetalhes> listar(PageRequest pageRequest) {
        return cartaoRepository.findAll(pageRequest).map(mapper::toDetalhes);
    }

    @Transactional
    public void mudarStatus(UUID id) {
        var cartao = cartaoRepository.findById(id).orElseThrow(RegistroNaoEncontradoException::new);

        cartao.setAtivo(!cartao.getAtivo());

        //opcional
        cartaoRepository.save(cartao);
    }

    public List<CartaoDetalhes> listarCartoesAtivos() {
       return cartaoRepository.findByAtivoTrue().stream().map(cartaoMapper::toDetalhes).toList();
    }
}
