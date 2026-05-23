package br.com.entrega.notificacao;

import br.com.entrega.interfaces.ServicoNotificacao;

public class ServicoNotificacaoWhatsApp implements ServicoNotificacao {
    @Override
    public void notificar(String destinatario, String mensagem) {
        System.out.println("WhatsApp enviado para " + destinatario + ": " + mensagem);
    }
}
