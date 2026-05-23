package br.com.entrega.notificacao;

import br.com.entrega.interfaces.ServicoNotificacao;

import java.util.Objects;

public class GerenciadorNotificacao implements ServicoNotificacao {
    private final ServicoNotificacao servicoNotificacao;

    public GerenciadorNotificacao(ServicoNotificacao servicoNotificacao) {
        this.servicoNotificacao = Objects.requireNonNull(servicoNotificacao, "servicoNotificacao nao pode ser nulo");
    }

    @Override
    public void notificar(String destinatario, String mensagem) {
        servicoNotificacao.notificar(destinatario, mensagem);
    }
}
