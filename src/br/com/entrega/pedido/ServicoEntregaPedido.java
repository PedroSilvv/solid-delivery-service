package br.com.entrega.pedido;

import br.com.entrega.interfaces.GerenciamentoEntrega;

import java.util.Objects;

public class ServicoEntregaPedido implements GerenciamentoEntrega {
    private final RepositorioPedido repositorioPedido;

    public ServicoEntregaPedido(RepositorioPedido repositorioPedido) {
        this.repositorioPedido = Objects.requireNonNull(repositorioPedido, "repositorioPedido nao pode ser nulo");
    }

    @Override
    public void atribuirEntregador(String idDoPedido, String nomeDoEntregador) {
        repositorioPedido.buscarPorId(idDoPedido)
                .orElseThrow(() -> new IllegalArgumentException("Pedido nao encontrado: " + idDoPedido))
                .atribuirEntregador(nomeDoEntregador);

        System.out.println("Entregador " + nomeDoEntregador + " atribuido ao pedido " + idDoPedido);
    }
}
