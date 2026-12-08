package repository;

import model.Pedido;

public class MysqlPedidoRepository implements PedidoRepository {
    @Override 
    public void salvar(Pedido pedido) {
        System.out.println("Salvando pedido de " + pedido.getNome() + " no banco MySQL");
    }
}
