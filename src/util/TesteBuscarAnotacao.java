package util;

import java.util.ArrayList;

import dao.AnotacaoDAO;
import model.Anotacao;

public class TesteBuscarAnotacao {

    public static void main(String[] args) {

        AnotacaoDAO dao = new AnotacaoDAO();

        ArrayList<Anotacao> anotacoes = dao.buscarPorTitulo("Java");

        for (Anotacao anotacao : anotacoes) {

            System.out.println("ID: " + anotacao.getId());
            System.out.println("Título: " + anotacao.getTitulo());
            System.out.println("Categoria: " + anotacao.getCategoria());
            System.out.println("Favorito: " + anotacao.isFavorito());

            System.out.println("--------------------");
        }
    }
}