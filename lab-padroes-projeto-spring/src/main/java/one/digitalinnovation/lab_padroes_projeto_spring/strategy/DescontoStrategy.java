package one.digitalinnovation.lab_padroes_projeto_spring.strategy;

import java.math.BigDecimal;

public interface DescontoStrategy {
    
    BigDecimal calcularDesconto(BigDecimal valorTotal, int quantidade);
}
