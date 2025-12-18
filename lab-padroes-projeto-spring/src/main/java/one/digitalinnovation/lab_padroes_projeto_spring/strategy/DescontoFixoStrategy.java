package one.digitalinnovation.lab_padroes_projeto_spring.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DescontoFixoStrategy implements DescontoStrategy{

    @Override
    public BigDecimal calcularDesconto(BigDecimal valorTotal, int quantidade) {
        return BigDecimal.valueOf(10);
    }
}
