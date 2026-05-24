package dao;

import model.Aluno;
import java.sql.Connection;
import java.sql.PreparedStatement;
import util.ConnectionFactory;

public class AlunoDAO {

    public void salvar(Aluno aluno) {

        String sql = "INSERT INTO aluno (nome,email,matricula) VALUES (?,?,?)";

        try {
            Connection conn = ConnectionFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, aluno.getNome());
            ps.setString(2, aluno.getEmail()); // AGORA CORRETO
            ps.setString(3, aluno.getMatricula());

            ps.executeUpdate();

            System.out.println("Aluno salvo com sucesso!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}