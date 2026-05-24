package model;

public abstract class Pagamento {
    protected double valor;

    public abstract boolean realizarPagamento(double valor);
}
