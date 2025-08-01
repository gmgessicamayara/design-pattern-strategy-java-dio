package service;

import strategy.Notificador;

public class NotificationService {
    private Notificador notificador;

    public NotificationService(Notificador notificador) {
        this.notificador = notificador;
    }

    public void mudarEstrategia(Notificador novoNotificador) {
        this.notificador = novoNotificador;
    }

    public void enviarNotificacao(String mensagem) {
        notificador.notificar(mensagem);
    }
}
