package br.com.entrega.pagamento;

import java.math.BigDecimal;

public interface FormaPagamento {
    void pagar(BigDecimal valor);
}
