package util;

import java.time.LocalDateTime;

import dao.AnotacaoDAO;
import model.Anotacao;

public class TesteAtualizarAnotacao {

    public static void main(String[] args) {

        Anotacao anotacao = new Anotacao(
            2,
        	"MySQL - Conteúdo atualizado",
        	"Revisar SELECT, INSERT, UPDATE e DELETE.",
            LocalDateTime.now()
        );

        AnotacaoDAO dao = new AnotacaoDAO();

        dao.atualizar(anotacao);
    }
}