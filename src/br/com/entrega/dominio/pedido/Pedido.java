package br.com.entrega.dominio.pedido;

import br.com.entrega.dominio.produto.Produto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Pedido {
    private final String id;
    private final String nomeDoCliente;
    private final LocalDateTime criadoEm;
    private final List<Produto> produtos;
    private String nomeDoEntregador;

    public Pedido(String nomeDoCliente) {
        this.id = UUID.randomUUID().toString();
        this.nomeDoCliente = Objects.requireNonNull(nomeDoCliente, "nomeDoCliente nao pode ser nulo");
        this.criadoEm = LocalDateTime.now();
        this.produtos = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNomeDoCliente() {
        return nomeDoCliente;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public List<Produto> getProdutos() {
        return Collections.unmodifiableList(produtos);
    }

    public String getNomeDoEntregador() {
        return nomeDoEntregador;
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(Objects.requireNonNull(produto, "produto nao pode ser nulo"));
    }

    public BigDecimal getTotal() {
        return produtos.stream()
                .map(Produto::getPreco)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void atribuirEntregador(String nomeDoEntregador) {
        this.nomeDoEntregador = Objects.requireNonNull(nomeDoEntregador, "nomeDoEntregador nao pode ser nulo");
    }
}
