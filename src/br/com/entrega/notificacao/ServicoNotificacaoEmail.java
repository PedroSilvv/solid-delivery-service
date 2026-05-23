package br.com.entrega.notificacao;

import br.com.entrega.interfaces.ServicoNotificacao;

public class ServicoNotificacaoEmail implements ServicoNotificacao {
    @Override
    public void notificar(String destinatario, String mensagem) {
        System.out.println("Email enviado para " + destinatario + ": " + mensagem);
    }
}
