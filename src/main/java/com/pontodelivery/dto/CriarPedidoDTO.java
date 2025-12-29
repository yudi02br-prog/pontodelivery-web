package com.pontodelivery.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class CriarPedidoDTO {

    @NotEmpty
    private List<ItemPedidoDTO> itens;

    public List<ItemPedidoDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedidoDTO> itens) {
        this.itens = itens;
    }
}
