package br.com.entrega.pagamento;

import java.math.BigDecimal;

public class PagamentoPix implements FormaPagamento {
    @Override
    public void pagar(BigDecimal valor) {
        System.out.println("Pagamento via PIX confirmado no valor de R$ " + valor);
    }
}
