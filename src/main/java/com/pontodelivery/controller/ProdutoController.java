package com.pontodelivery.controller;

import com.pontodelivery.dto.ProdutoDTO;
import com.pontodelivery.model.Produto;
import com.pontodelivery.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
@CrossOrigin(origins = "*")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // =========================
    // CADASTRAR PRODUTO
    // =========================
    @PostMapping
    public Produto cadastrar(@RequestBody @Valid ProdutoDTO dto) {
        return produtoService.salvar(dto);
    }

    // =========================
    // LISTAR PRODUTOS
    // =========================
    @GetMapping
    public List<Produto> listar() {
        return produtoService.listarTodos();
    }

    // =========================
    // BUSCAR POR ID
    // =========================
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id);
    }

    // =========================
    // REMOVER PRODUTO
    // =========================
    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        produtoService.remover(id);
    }
}
