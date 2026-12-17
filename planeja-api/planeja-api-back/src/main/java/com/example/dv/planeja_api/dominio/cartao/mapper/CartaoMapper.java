package com.example.dv.planeja_api.dominio.cartao.mapper;

import com.example.dv.planeja_api.dominio.cartao.dto.CartaoDetalhes;
import com.example.dv.planeja_api.dominio.cartao.dto.CartaoForm;
import com.example.dv.planeja_api.dominio.cartao.model.CartaoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CartaoMapper {

    CartaoEntity toEntity(CartaoForm cartaoForm);

    CartaoDetalhes toDetalhes(CartaoEntity cartaoEntity);

    void update(@MappingTarget CartaoEntity entity, CartaoForm dadosAtualizacao);
}
