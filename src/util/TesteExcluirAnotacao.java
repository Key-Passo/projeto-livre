package util;

import dao.AnotacaoDAO;

public class TesteExcluirAnotacao {

    public static void main(String[] args) {

        AnotacaoDAO dao = new AnotacaoDAO();

        dao.excluir(2);
    }
}