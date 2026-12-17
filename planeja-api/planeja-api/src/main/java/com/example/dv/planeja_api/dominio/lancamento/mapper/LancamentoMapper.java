package com.example.dv.planeja_api.dominio.lancamento.mapper;

import com.example.dv.planeja_api.dominio.cartao.model.CartaoEntity;
import com.example.dv.planeja_api.dominio.categoria.model.CategoriaEntity;
import com.example.dv.planeja_api.dominio.lancamento.dto.LancamentoDetalhes;
import com.example.dv.planeja_api.dominio.lancamento.dto.LancamentoForm;
import com.example.dv.planeja_api.dominio.lancamento.model.LancamentoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LancamentoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categoria", source = "categoria")
    @Mapping(target = "cartao", source = "cartao")
    LancamentoEntity toEntity(LancamentoForm lancamentoForm, CategoriaEntity categoria, CartaoEntity cartao);

    @Mapping(target = "categoriaId", source = "categoria.id")
    @Mapping(target = "categoriaNome", source = "categoria.nome")
    @Mapping(target = "cartaoId", source = "cartao.id")
    @Mapping(target = "cartaoNome", source = "cartao.nome")
    LancamentoDetalhes toDetalhes(LancamentoEntity lancamentoEntity);
}
