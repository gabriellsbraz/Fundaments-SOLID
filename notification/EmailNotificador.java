package notification;

import model.Pedido;

public class EmailNotificador implements Notificador{
    @Override 
    public void notificar(Pedido pedido){
        System.out.println("Enviando e-mail para " + pedido.getEmail());
    }
}
