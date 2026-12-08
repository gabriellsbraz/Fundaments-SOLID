import java.util.ArrayList;
import java.util.List;

import model.Pedido;
import notification.EmailNotificador;
import discount.*;
import payment.*;
import repository.MysqlPedidoRepository;
import service.PedidoService;
import validador.ValidadorPedidoPadrao;


public class Main {
    public static void main(String[] args) {
        Pedido pedido1 = new Pedido("Gabriel", 100, new DescontoVip(), "gabriel@email.com");
        Pedido pedido2 = new Pedido("Camila", 50, new DescontoComum(), "camilaemail.com");

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(pedido1);
        pedidos.add(pedido2);

        PedidoService service = new PedidoService(
            new ValidadorPedidoPadrao(),
            new PagamentoPix(),
            new MysqlPedidoRepository(),
            new EmailNotificador()
        );

        for (Pedido p : pedidos) {
            try {
                service.processar(p);
            } catch (IllegalArgumentException e) {
                System.out.println("Pedido de " + p.getNome() + " recusado: " + e.getMessage());
            }
                System.out.println("---");
        }
    }
}


