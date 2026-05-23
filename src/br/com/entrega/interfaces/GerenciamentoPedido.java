package br.com.entrega.interfaces;

import br.com.entrega.dominio.pedido.Pedido;

public interface GerenciamentoPedido {
    Pedido criarPedido(String nomeDoCliente);

    void salvarPedido(Pedido pedido);
}
