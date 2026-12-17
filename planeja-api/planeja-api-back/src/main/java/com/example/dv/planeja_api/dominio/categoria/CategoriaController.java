package com.example.dv.planeja_api.dominio.categoria;

import com.example.dv.planeja_api.dominio.cartao.dto.CartaoDetalhes;
import com.example.dv.planeja_api.dominio.categoria.dto.CategoriaDetalhes;
import com.example.dv.planeja_api.dominio.categoria.dto.CategoriaForm;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    CategoriaService categoriaService;

    @PostMapping
    private ResponseEntity<CategoriaDetalhes> criar(@RequestBody @Valid CategoriaForm categoriaForm)  {
            categoriaService.criar(categoriaForm);
            return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public Page<CategoriaDetalhes> listar(@RequestParam(value= "page", defaultValue = "0") int page, @RequestParam(value = "size", defaultValue = "10") int size) {
        var pageRequest = PageRequest.of(page,size);
        return categoriaService.listar(pageRequest);
    }

    @PatchMapping("{id}/status")
    public ResponseEntity<Void> mudarStatus(@PathVariable UUID id) {
        categoriaService.mudarStatus(id);
        return ResponseEntity.noContent().build();
    }

}
