package util;

import java.sql.Connection;
import java.sql.SQLException;

public class teste {

    public static void main(String[] args) {

        try {
            Connection conexao = Conexao.conectar();

            System.out.println("Conexão realizada com sucesso!");

            conexao.close();

        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco:");
            e.printStackTrace();
        }
    }
}
