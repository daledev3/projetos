package com.example.dv.planeja_api.dominio.cartao;

import com.example.dv.planeja_api.dominio.cartao.model.CartaoEntity;
import com.example.dv.planeja_api.dominio.categoria.model.CategoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.UUID;

@Repository
public interface CartaoRepository extends JpaRepository<CartaoEntity, UUID> {

    Optional<CartaoEntity> findIdByNome(String nome);

    @Query("""
    select c from CartaoEntity c where (:id is null or c.id != :id) and c.nome = :nome
    """)
    List<CartaoEntity> findByNomeAndNotId(@Param("nome") String nome, @Param("id") UUID id);

    List<CartaoEntity> findByAtivoTrue();
}
