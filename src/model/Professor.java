package model;

public class Professor extends Pessoa implements Autenticavel {

    private double salario;

    @Override
    public void exibirPerfil() {
        System.out.println("Professor: " + getNome());
    }

    @Override
    public boolean login(String usuario, String senha) {
        return true;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
``