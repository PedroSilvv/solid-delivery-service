package br.com.entrega.pagamento;

import br.com.entrega.dominio.pedido.Pedido;

import java.util.Objects;

public class ProcessadorPagamento {
    private FormaPagamento formaPagamento;

    public ProcessadorPagamento(FormaPagamento formaPagamento) {
        definirFormaPagamento(formaPagamento);
    }

    public void definirFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = Objects.requireNonNull(formaPagamento, "formaPagamento nao pode ser nula");
    }

    public void processar(Pedido pedido) {
        formaPagamento.pagar(pedido.getTotal());
    }
}
