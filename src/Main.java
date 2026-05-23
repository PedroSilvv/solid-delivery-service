import br.com.entrega.dominio.pedido.Pedido;
import br.com.entrega.dominio.produto.Bebida;
import br.com.entrega.dominio.produto.Hamburguer;
import br.com.entrega.dominio.produto.Pizza;
import br.com.entrega.interfaces.GeradorRelatorio;
import br.com.entrega.interfaces.GerenciamentoEntrega;
import br.com.entrega.interfaces.GerenciamentoPedido;
import br.com.entrega.interfaces.ServicoNotificacao;
import br.com.entrega.notificacao.GerenciadorNotificacao;
import br.com.entrega.notificacao.ServicoNotificacaoEmail;
import br.com.entrega.pagamento.PagamentoCartao;
import br.com.entrega.pagamento.PagamentoDinheiro;
import br.com.entrega.pagamento.PagamentoPix;
import br.com.entrega.pagamento.ProcessadorPagamento;
import br.com.entrega.pedido.CriadorPedido;
import br.com.entrega.pedido.RepositorioPedidoBase;
import br.com.entrega.pedido.ServicoEntregaPedido;
import br.com.entrega.pedido.ServicoExibicaoPedido;
import br.com.entrega.pedido.ServicoPedido;
import br.com.entrega.pedido.ServicoRelatorioPedido;

public class Main {
    public static void main(String[] args) {
        CriadorPedido criadorPedido = new CriadorPedido();
        RepositorioPedidoBase repositorioPedido = new RepositorioPedidoBase();
        ServicoExibicaoPedido exibicaoPedido = new ServicoExibicaoPedido();

        GerenciamentoPedido gerenciamentoPedido = new ServicoPedido(criadorPedido, repositorioPedido);
        GeradorRelatorio geradorRelatorio = new ServicoRelatorioPedido(repositorioPedido);
        GerenciamentoEntrega gerenciamentoEntrega = new ServicoEntregaPedido(repositorioPedido);
        ServicoNotificacao notificacao = new GerenciadorNotificacao(new ServicoNotificacaoEmail());

        Pedido pedido = gerenciamentoPedido.criarPedido("Pedro");
        pedido.adicionarProduto(new Pizza("Pizza de calabresa", 45.90, "Grande"));
        pedido.adicionarProduto(new Hamburguer("Hamburguer artesanal", 28.50, true));
        pedido.adicionarProduto(new Bebida("Suco natural", 9.90, 500));

        gerenciamentoPedido.salvarPedido(pedido);
        exibicaoPedido.exibir(pedido);

        ProcessadorPagamento processadorPagamento = new ProcessadorPagamento(new PagamentoCartao());
        processadorPagamento.processar(pedido);

        processadorPagamento.definirFormaPagamento(new PagamentoPix());
        processadorPagamento.processar(pedido);

        processadorPagamento.definirFormaPagamento(new PagamentoDinheiro());
        processadorPagamento.processar(pedido);

        gerenciamentoEntrega.atribuirEntregador(pedido.getId(), "Carlos");
        notificacao.notificar(pedido.getNomeDoCliente(), "Seu pedido saiu para entrega.");

        geradorRelatorio.gerar();
    }
}
