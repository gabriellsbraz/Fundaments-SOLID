package notification;
import model.Pedido;

public interface Notificador {
    void notificar(Pedido pedido);
}
