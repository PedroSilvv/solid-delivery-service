package br.com.entrega.dominio.produto;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class Produto {
    private final String nome;
    private final BigDecimal preco;

    protected Produto(String nome, double preco) {
        this.nome = Objects.requireNonNull(nome, "nome nao pode ser nulo");
        this.preco = BigDecimal.valueOf(preco);
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public abstract String getDescricao();
}
