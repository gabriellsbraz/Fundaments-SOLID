package payment;

public class PagamentoBoleto implements Pagamento{
    @Override 
    public void pagar(double valor) {
        System.out.println("Pagando R$ " + valor + " via boleto.");
    }
}
