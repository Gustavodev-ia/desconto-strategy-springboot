package one.digitalinnovation.lab_padroes_projeto_spring.service;

import one.digitalinnovation.lab_padroes_projeto_spring.model.Pedido;
import one.digitalinnovation.lab_padroes_projeto_spring.model.Produto;
import one.digitalinnovation.lab_padroes_projeto_spring.repository.PedidoRepository;
import one.digitalinnovation.lab_padroes_projeto_spring.repository.ProdutoRepository;
import one.digitalinnovation.lab_padroes_projeto_spring.strategy.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

@Service
public class PedidoService {

    private final ProdutoRepository produtoRepository;
    private final PedidoRepository pedidoRepository;

    private final Map<TipoDesconto, DescontoStrategy> strategies;

    public PedidoService(
            ProdutoRepository produtoRepository,
            PedidoRepository pedidoRepository,
            DescontoFixoStrategy fixo,
            DescontoPercentualStrategy percentual,
            DescontoPorQuantidadeStrategy quantidade
    ) {
        this.produtoRepository = produtoRepository;
        this.pedidoRepository = pedidoRepository;

        this.strategies = Map.of(
                TipoDesconto.FIXO, fixo,
                TipoDesconto.PERCENTUAL, percentual,
                TipoDesconto.QUANTIDADE, quantidade
        );
    }

    public Pedido criarPedido(Long produtoId, int quantidade, TipoDesconto tipoDesconto) {

        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        BigDecimal valorTotal = produto.getPreco()
                .multiply(BigDecimal.valueOf(quantidade));

        DescontoStrategy strategy = strategies.get(tipoDesconto);

        BigDecimal desconto = strategy.calcularDesconto(valorTotal, quantidade);

        BigDecimal precoFinal = valorTotal.subtract(desconto);

        Pedido pedido = new Pedido(produto, quantidade, desconto, precoFinal);

        return pedidoRepository.save(pedido);
    }
}
