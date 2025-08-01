import service.NotificationService;
import strategy.EmailNotificador;
import strategy.SmsNotificador;
import strategy.WhatsAppNotificador;

public class Main {
    public static void main(String[] args) {
        NotificationService service = new NotificationService(new EmailNotificador());
        service.enviarNotificacao("Seu pedido foi recebido!");

        service.mudarEstrategia(new SmsNotificador());
        service.enviarNotificacao("Seu pedido está em rota de entrega.");

        service.mudarEstrategia(new WhatsAppNotificador());
        service.enviarNotificacao("Pedido entregue! Obrigado pela preferência.");
    }
}
