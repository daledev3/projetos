package com.example.dv.planeja_api.dominio.cartao.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import javax.naming.Name;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "cartao")
@Getter
@Setter
public class CartaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="codigo")
    private UUID id;

    @Column(name = "nome", nullable = false, length = 30)
    private String nome;

    @Column(name= "bandeira_cartao")
    @Enumerated(EnumType.STRING)
    private BandeiraCartao bandeiraCartao;

    @Column(name="data_cadastro")
    private LocalDateTime dataCadastro;

    @Column(name="ativo")
    private Boolean ativo = true;

    @PrePersist
    public void prePersist() {
        setDataCadastro(LocalDateTime.now());
    }
}
