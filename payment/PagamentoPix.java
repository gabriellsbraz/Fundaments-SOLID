package payment;

public class PagamentoPix implements Pagamento{
    @Override 
    public void pagar(double valor) {
        System.out.println("Pagando R$ " + valor + " via PIX");
    }
}
 