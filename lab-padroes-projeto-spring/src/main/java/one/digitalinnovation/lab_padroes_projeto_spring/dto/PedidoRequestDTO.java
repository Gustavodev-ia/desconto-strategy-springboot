package one.digitalinnovation.lab_padroes_projeto_spring.dto;

import one.digitalinnovation.lab_padroes_projeto_spring.strategy.TipoDesconto;

public class PedidoRequestDTO {
    private Long produtoId;
    private int quantidade;
    private TipoDesconto tipoDesconto;

    public Long getProdutoId() {
        return produtoId;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public TipoDesconto getTipoDesconto() {
        return tipoDesconto;
    }
}
