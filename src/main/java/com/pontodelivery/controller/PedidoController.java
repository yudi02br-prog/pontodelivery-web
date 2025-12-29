package com.pontodelivery.controller;

import com.pontodelivery.dto.AtualizarStatusPedidoDTO;
import com.pontodelivery.dto.CriarPedidoDTO;
import com.pontodelivery.dto.FinalizarPedidoDTO;
import com.pontodelivery.model.Pedido;
import com.pontodelivery.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // =========================
    // CRIAR PEDIDO
    // =========================
    @PostMapping
    public Pedido criar(@RequestBody @Valid CriarPedidoDTO dto) {
        return pedidoService.criarPedido(dto);
    }

    // =========================
    // LISTAR PEDIDOS
    // =========================
    @GetMapping
    public List<Pedido> listar() {
        return pedidoService.listar();
    }

    // =========================
    // BUSCAR PEDIDO POR ID
    // =========================
    @GetMapping("/{id}")
    public Pedido buscarPorId(@PathVariable Long id) {
        return pedidoService.buscarPorId(id);
    }

    // =========================
    // FINALIZAR PEDIDO (PAGAMENTO)
    // =========================
    @PostMapping("/finalizar")
    public Pedido finalizar(@RequestBody @Valid FinalizarPedidoDTO dto) {
        return pedidoService.finalizarPedido(dto.getPedidoId());
    }

    // =========================
    // ATUALIZAR STATUS DO PEDIDO
    // =========================
    @PatchMapping("/{id}/status")
    public Pedido atualizarStatus(
            @PathVariable Long id,
            @RequestBody @Valid AtualizarStatusPedidoDTO dto
    ) {
        return pedidoService.atualizarStatus(id, dto.getStatus());
    }
}
