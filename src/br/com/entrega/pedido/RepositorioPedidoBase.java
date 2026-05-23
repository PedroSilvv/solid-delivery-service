package br.com.entrega.pedido;

import br.com.entrega.dominio.pedido.Pedido;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class RepositorioPedidoBase implements RepositorioPedido {
    private final Map<String, Pedido> pedidos = new LinkedHashMap<>();

    @Override
    public void salvar(Pedido pedido) {
        pedidos.put(pedido.getId(), pedido);
        System.out.println("Pedido salvo: " + pedido.getId());
    }

    @Override
    public Optional<Pedido> buscarPorId(String idDoPedido) {
        return Optional.ofNullable(pedidos.get(idDoPedido));
    }

    @Override
    public Collection<Pedido> buscarTodos() {
        return pedidos.values();
    }
}
