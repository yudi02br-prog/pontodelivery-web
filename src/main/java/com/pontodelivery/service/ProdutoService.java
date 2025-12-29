package com.pontodelivery.service;

import com.pontodelivery.dto.ProdutoDTO;
import com.pontodelivery.model.Produto;
import com.pontodelivery.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto salvar(ProdutoDTO dto) {
        Produto produto = new Produto(dto.getNome(), dto.getPreco());
        return produtoRepository.save(produto);
    }

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public Produto atualizar(Long id, ProdutoDTO dto) {
        Produto produto = buscarPorId(id);
        produto.setNome(dto.getNome());
        produto.setPreco(dto.getPreco());
        return produtoRepository.save(produto);
    }

    public void remover(Long id) {
        Produto produto = buscarPorId(id);
        produtoRepository.delete(produto);
    }
}
