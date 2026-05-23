package br.com.entrega.pedido;

import br.com.entrega.dominio.pedido.Pedido;

public class CriadorPedido {
    public Pedido criar(String nomeDoCliente) {
        return new Pedido(nomeDoCliente);
    }
}
