package model;

public class Aluno extends Pessoa implements Autenticavel {

    private String matricula;

    @Override
    public void exibirPerfil() {
        System.out.println("Aluno: " + getNome());
    }

    @Override
    public boolean login(String usuario, String senha) {
        System.out.println("Login realizado");
        return true;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}
