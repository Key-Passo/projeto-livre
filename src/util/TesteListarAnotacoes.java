package util;

import java.util.ArrayList;

import dao.AnotacaoDAO;
import model.Anotacao;

public class TesteListarAnotacoes {

    public static void main(String[] args) {

        AnotacaoDAO dao = new AnotacaoDAO();

        ArrayList<Anotacao> anotacoes = dao.listar();

        for (Anotacao anotacao : anotacoes) {

            System.out.println("ID: " + anotacao.getId());

            System.out.println("Título: " + anotacao.getTitulo());

            System.out.println("Texto: " + anotacao.getTexto());

            System.out.println("Data: " + anotacao.getDataCriacao());

            System.out.println("-------------------------");
        }
    }
}