import model.*;
import thread.ProcessadorPagamentoThread;

public class Main {

    public static void main(String[] args) {

        // TESTE THREAD
        Pagamento pagamento = new PagamentoPix();
        Thread t1 = new Thread(new ProcessadorPagamentoThread(pagamento));
        t1.start();

        // TESTE ALUNO
        Aluno aluno = new Aluno();
        aluno.setNome("Jacqueline");
        aluno.setMatricula("123");

        aluno.exibirPerfil();
    }
}   