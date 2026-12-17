package com.example.dv.planeja_api.dominio.cartao;

import com.example.dv.planeja_api.dominio.cartao.dto.CartaoDetalhes;
import com.example.dv.planeja_api.dominio.cartao.dto.CartaoForm;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;


@RestController
@RequestMapping("/cartao")
public class CartaoController {

    @Autowired
    CartaoService cartaoService;

    @PostMapping
    public ResponseEntity<CartaoDetalhes> criar(@RequestBody @Valid CartaoForm cartaoForm) {
            CartaoDetalhes cartaoDetalhes = cartaoService.criar(cartaoForm);
            return ResponseEntity.status(HttpStatus.CREATED).body(cartaoDetalhes);
    }



    @GetMapping("{id}")
    public ResponseEntity<CartaoDetalhes> obterDetalhes(@PathVariable UUID id) {
        CartaoDetalhes result = cartaoService.obterDetalhes(id);
        return ResponseEntity.ok(result);
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> AtualizarDetalhes(@PathVariable UUID id, @RequestBody CartaoForm dadosAtualizacao) {
        cartaoService.atualizarDetalhes(id, dadosAtualizacao);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public Page<CartaoDetalhes> listar(@RequestParam(value= "page", defaultValue = "0") int page, @RequestParam(value = "size", defaultValue = "10") int size) {
        var pageRequest = PageRequest.of(page,size);
        return cartaoService.listar(pageRequest);
    }

    @PatchMapping("{id}/status")
    public ResponseEntity<Void> mudarStatus(@PathVariable UUID id) {
        cartaoService.mudarStatus(id);
        return ResponseEntity.noContent().build();
    }
}
