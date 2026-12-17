package com.example.dv.planeja_api.dominio.lancamento;

import com.example.dv.planeja_api.dominio.cartao.CartaoService;
import com.example.dv.planeja_api.dominio.cartao.dto.CartaoDetalhes;
import com.example.dv.planeja_api.dominio.categoria.CategoriaService;
import com.example.dv.planeja_api.dominio.categoria.dto.CategoriaDetalhes;
import com.example.dv.planeja_api.dominio.lancamento.dto.LancamentoDetalhes;
import com.example.dv.planeja_api.dominio.lancamento.dto.LancamentoForm;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("lancamentos")
public class CadastroLancamentoController {

    @Autowired
    LancamentoService lancamentoService;

    @Autowired
    CategoriaService categoriaService;

    @Autowired
    CartaoService cartaoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LancamentoDetalhes criar(@RequestBody @Valid LancamentoForm lancamentoForm) {
        return lancamentoService.criar(lancamentoForm);
    }

    @GetMapping("listar-categorias")
    public List<CategoriaDetalhes> listarCategoriasAtivas() {
       return categoriaService.listarCategoriasAtivas();
    }

    @GetMapping("listar-cartoes")
    public List<CartaoDetalhes> listarCartoesAtivos() {
        return cartaoService.listarCartoesAtivos();
    }
}
