package br.com.entrega.pedido;

import br.com.entrega.dominio.pedido.Pedido;
import br.com.entrega.dominio.produto.Produto;

import java.text.NumberFormat;
import java.util.Locale;

public class ServicoExibicaoPedido {
    private final NumberFormat formatadorDeMoeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    public void exibir(Pedido pedido) {
        System.out.println("Pedido: " + pedido.getId());
        System.out.println("Cliente: " + pedido.getNomeDoCliente());
        System.out.println("Criado em: " + pedido.getCriadoEm());
        System.out.println("Itens:");

        for (Produto produto : pedido.getProdutos()) {
            System.out.println("- " + produto.getDescricao() + " | " + formatadorDeMoeda.format(produto.getPreco()));
        }

        System.out.println("Total: " + formatadorDeMoeda.format(pedido.getTotal()));
    }
}
