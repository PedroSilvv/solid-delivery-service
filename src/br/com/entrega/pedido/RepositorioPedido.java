package br.com.entrega.pedido;

import br.com.entrega.dominio.pedido.Pedido;

import java.util.Collection;
import java.util.Optional;

public interface RepositorioPedido {
    void salvar(Pedido pedido);

    Optional<Pedido> buscarPorId(String idDoPedido);

    Collection<Pedido> buscarTodos();
}
