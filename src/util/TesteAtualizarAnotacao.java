package util;

import java.time.LocalDateTime;

import dao.AnotacaoDAO;
import model.Anotacao;

public class TesteAtualizarAnotacao {

    public static void main(String[] args) {

        Anotacao anotacao = new Anotacao(
            3,
            "Estudar Java - Atualizado",
            "Revisar classes, objetos e banco de dados.",
            LocalDateTime.now(),
            "Pessoal",
            false
        );

        AnotacaoDAO dao = new AnotacaoDAO();

        dao.atualizar(anotacao);

    }
}