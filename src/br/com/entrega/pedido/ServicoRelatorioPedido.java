package br.com.entrega.pedido;

import br.com.entrega.interfaces.GeradorRelatorio;

import java.util.Objects;

public class ServicoRelatorioPedido implements GeradorRelatorio {
    private final RepositorioPedido repositorioPedido;

    public ServicoRelatorioPedido(RepositorioPedido repositorioPedido) {
        this.repositorioPedido = Objects.requireNonNull(repositorioPedido, "repositorioPedido nao pode ser nulo");
    }

    @Override
    public void gerar() {
        int totalPedidos = repositorioPedido.buscarTodos().size();
        System.out.println("Relatorio de pedidos: " + totalPedidos + " pedido(s) cadastrado(s).");
    }
}
