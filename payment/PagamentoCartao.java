package payment;

public class PagamentoCartao implements Pagamento{
    @Override 
    public void pagar(double valor) {
        System.out.println("Pagando R$ " + valor + " via cartão");
    }
}
