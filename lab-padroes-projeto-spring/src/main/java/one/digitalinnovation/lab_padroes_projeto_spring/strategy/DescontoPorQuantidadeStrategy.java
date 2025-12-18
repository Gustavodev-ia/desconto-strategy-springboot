package one.digitalinnovation.lab_padroes_projeto_spring.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;


@Component
public class DescontoPorQuantidadeStrategy implements DescontoStrategy{

    @Override
    public BigDecimal calcularDesconto(BigDecimal valorTotal, int quantidade) {
        if(quantidade > 5){
            return valorTotal.multiply(BigDecimal.valueOf(0.15));
        }else {
            return BigDecimal.ZERO;
        }
    }
}
