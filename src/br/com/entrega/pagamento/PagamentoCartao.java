package br.com.entrega.pagamento;

import java.math.BigDecimal;

public class PagamentoCartao implements FormaPagamento {
    @Override
    public void pagar(BigDecimal valor) {
        System.out.println("Pagamento com cartao aprovado no valor de R$ " + valor);
    }
}
