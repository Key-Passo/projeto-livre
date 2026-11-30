package util;

import java.time.LocalDateTime;

import model.Anotacao;
import dao.AnotacaoDAO;

public class TesteInserirAnotacao {

    public static void main(String[] args) {

        Anotacao anotacao = new Anotacao(
            1,
            "Estudar Java",
            "Revisar classes, objetos e métodos.",
            LocalDateTime.now()
        );

        AnotacaoDAO dao = new AnotacaoDAO();

        dao.inserir(anotacao);
    }
}