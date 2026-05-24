package thread;

import model.Pagamento;

public class ProcessadorPagamentoThread implements Runnable {

    private Pagamento pagamento;

    public ProcessadorPagamentoThread(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    @Override
    public void run() {
        System.out.println("Processando pagamento...");
        pagamento.realizarPagamento(100);
    }
}
