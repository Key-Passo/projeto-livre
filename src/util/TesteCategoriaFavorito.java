package util;

import java.time.LocalDateTime;

import dao.AnotacaoDAO;
import model.Anotacao;

public class TesteCategoriaFavorito {

    public static void main(String[] args) {

        AnotacaoDAO dao = new AnotacaoDAO();

        Anotacao anotacao = new Anotacao(
            0,
            "Estudar Java",
            "Revisar classes e objetos",
            LocalDateTime.now(),
            "Estudos",
            true
        );

        dao.inserir(anotacao);

    }
}