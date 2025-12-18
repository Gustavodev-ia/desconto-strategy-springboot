package one.digitalinnovation.lab_padroes_projeto_spring.model;


import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int quantidade;
    private BigDecimal descontoAplicado;
    private BigDecimal precoFinal;
    @ManyToOne
    private Produto produto;

    public Pedido(Long id, int quantidade, BigDecimal descontoAplicado, BigDecimal precoFinal, Produto produto) {
        this.id = id;
        this.quantidade = quantidade;
        this.descontoAplicado = descontoAplicado;
        this.precoFinal = precoFinal;
        this.produto = produto;
    }

    public Pedido(Produto produto, int quantidade, BigDecimal desconto, BigDecimal precoFinal) {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getDescontoAplicado() {
        return descontoAplicado;
    }

    public void setDescontoAplicado(BigDecimal descontoAplicado) {
        this.descontoAplicado = descontoAplicado;
    }

    public BigDecimal getPrecoFinal() {
        return precoFinal;
    }

    public void setPrecoFinal(BigDecimal precoFinal) {
        this.precoFinal = precoFinal;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }
}
