package br.com.entrega.pedido;

import br.com.entrega.dominio.pedido.Pedido;
import br.com.entrega.interfaces.GerenciamentoPedido;

import java.util.Objects;

public class ServicoPedido implements GerenciamentoPedido {
    private final CriadorPedido criadorPedido;
    private final RepositorioPedido repositorioPedido;

    public ServicoPedido(CriadorPedido criadorPedido, RepositorioPedido repositorioPedido) {
        this.criadorPedido = Objects.requireNonNull(criadorPedido, "criadorPedido nao pode ser nulo");
        this.repositorioPedido = Objects.requireNonNull(repositorioPedido, "repositorioPedido nao pode ser nulo");
    }

    @Override
    public Pedido criarPedido(String nomeDoCliente) {
        return criadorPedido.criar(nomeDoCliente);
    }

    @Override
    public void salvarPedido(Pedido pedido) {
        repositorioPedido.salvar(pedido);
    }
}
