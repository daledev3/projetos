package com.example.dv.planeja_api.dominio.categoria.mapper;

import com.example.dv.planeja_api.dominio.categoria.dto.CategoriaDetalhes;
import com.example.dv.planeja_api.dominio.categoria.dto.CategoriaForm;
import com.example.dv.planeja_api.dominio.categoria.model.CategoriaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

    CategoriaDetalhes toDetalhes(CategoriaEntity categoriaEntity);

    CategoriaEntity toEntity(CategoriaForm categoriaform);
}
