package service;

import model.Pedido;
import notification.Notificador;
import payment.Pagamento;
import repository.PedidoRepository;
import validador.ValidadorPedido;

public class PedidoService {
    
    private ValidadorPedido validador;
    private Pagamento pagamento;
    private PedidoRepository repository;
    private Notificador notificador;

    public PedidoService(ValidadorPedido validador, Pagamento pagamento, PedidoRepository repository, Notificador notificador) {
        this.validador = validador;
        this.pagamento = pagamento;
        this.repository = repository;
        this.notificador = notificador;
    }

    public void processar(Pedido pedido) {
        validador.validar(pedido);
        pagamento.pagar(pedido.calcularValorFinal());
        repository.salvar(pedido);
        notificador.notificar(pedido);
    }
}
