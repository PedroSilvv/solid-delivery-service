package br.com.entrega.notificacao;

import br.com.entrega.interfaces.ServicoNotificacao;

public class ServicoNotificacaoSms implements ServicoNotificacao {
    @Override
    public void notificar(String destinatario, String mensagem) {
        System.out.println("SMS enviado para " + destinatario + ": " + mensagem);
    }
}
