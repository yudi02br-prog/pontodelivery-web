package com.pontodelivery.dto;

import jakarta.validation.constraints.NotNull;

public class FinalizarPedidoDTO {

    @NotNull
    private Long pedidoId;

    public Long getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(Long pedidoId) {
        this.pedidoId = pedidoId;
    }
}
