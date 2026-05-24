
package model;

public class PagamentoPix extends Pagamento {

    @Override
    public boolean realizarPagamento(double valor) {
        System.out.println("Pagamento via PIX: " + valor);
        return true;
    }
}