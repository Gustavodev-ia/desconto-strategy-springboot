package one.digitalinnovation.lab_padroes_projeto_spring.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;


@Component
public class DescontoPercentualStrategy implements DescontoStrategy{

    @Override
    public BigDecimal calcularDesconto(BigDecimal valorTotal, int quantidade) {
        return valorTotal.multiply(BigDecimal.valueOf(0.10));
    }
}
