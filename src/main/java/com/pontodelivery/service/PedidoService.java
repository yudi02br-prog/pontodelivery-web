package com.pontodelivery.service;

import com.pontodelivery.dto.CriarPedidoDTO;
import com.pontodelivery.dto.ItemPedidoDTO;
import com.pontodelivery.exception.RecursoNaoEncontradoException;
import com.pontodelivery.model.ItemPedido;
import com.pontodelivery.model.Pedido;
import com.pontodelivery.model.Produto;
import com.pontodelivery.model.StatusPedido;
import com.pontodelivery.repository.PedidoRepository;
import com.pontodelivery.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                          ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
    }

    // =========================
    // CRIAR PEDIDO
    // =========================
    public Pedido criarPedido(CriarPedidoDTO dto) {

        Pedido pedido = new Pedido();
        List<ItemPedido> itens = new ArrayList<>();

        double total = 0.0;

        for (ItemPedidoDTO itemDTO : dto.getItens()) {

            Produto produto = produtoRepository.findById(itemDTO.getProdutoId())
                    .orElseThrow(() ->
                            new RecursoNaoEncontradoException("Produto não encontrado")
                    );

            ItemPedido item = new ItemPedido();
            item.setProduto(produto);
            item.setQuantidade(itemDTO.getQuantidade());
            item.setPrecoUnitario(produto.getPreco());
            item.setPedido(pedido);

            total += produto.getPreco() * itemDTO.getQuantidade();
            itens.add(item);
        }

        pedido.setItens(itens);
        pedido.setTotal(total);
        // status e data criacao são definidos no @PrePersist da entidade Pedido

        return pedidoRepository.save(pedido);
    }

    // =========================
    // LISTAR PEDIDOS
    // =========================
    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    // =========================
    // BUSCAR PEDIDO POR ID
    // =========================
    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException("Pedido não encontrado")
                );
    }

    // =========================
    // FINALIZAR PEDIDO
    // =========================
    public Pedido finalizarPedido(Long pedidoId) {

        Pedido pedido = buscarPorId(pedidoId);

        if (pedido.getStatus() != StatusPedido.CRIADO) {
            throw new RuntimeException("Pedido não pode ser finalizado");
        }

        pedido.setStatus(StatusPedido.PAGO);
        return pedidoRepository.save(pedido);
    }

    // =========================
    // ATUALIZAR STATUS
    // =========================
    public Pedido atualizarStatus(Long pedidoId, StatusPedido status) {

        Pedido pedido = buscarPorId(pedidoId);
        pedido.setStatus(status);

        return pedidoRepository.save(pedido);
    }
}
