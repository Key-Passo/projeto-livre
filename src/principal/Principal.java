package principal;

import java.sql.SQLException;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import dao.AnotacaoDAO;
import controller.AnotacaoController;
import config.ConfiguracaoInicial;
import config.InicializadorBanco;
import view.AnotacaoView;
import view.ConfiguracaoView;

public class Principal {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> iniciar());
    }

    private static void iniciar() {

        ConfiguracaoView view = new ConfiguracaoView();

        try {

            System.out.println("===== KEYPASSO =====");

            // CONEXÃO COM MYSQL

            ConfiguracaoInicial config =
                view.solicitarConfiguracao();

            if (config == null) {
                return;
            }

            InicializadorBanco inicializador =
                new InicializadorBanco(config);

            // VERIFICAR BANCO DE DADOS

            if (!inicializador.bancoExiste()) {

                boolean autorizacao =
                    view.confirmarCriacaoBanco();

                if (!inicializador.prepararBanco(autorizacao)) {

                    System.out.println(
                        "Inicialização interrompida."
                    );

                    return;
                }
            }

            // VERIFICAR TABELA

            if (!inicializador.tabelaExiste()) {

                boolean autorizacao =
                    view.confirmarCriacaoTabela();

                if (!inicializador.prepararTabela(autorizacao)) {

                    System.out.println(
                        "Inicialização interrompida."
                    );

                    return;
                }
            }

            System.out.println(
                "KeyPasso inicializado com sucesso!"
            );

            // INICIALIZAR DAO E CONTROLLER

            AnotacaoDAO dao = new AnotacaoDAO(config);

            AnotacaoController controller =
                new AnotacaoController(dao);

            // ABRIR AGENDA

            JFrame janela = new JFrame(
                "KeyPasso - Anotações"
            );

            janela.setContentPane(
                new AnotacaoView(controller)
            );

            janela.setSize(1150, 720);

            janela.setMinimumSize(
                new Dimension(950, 600)
            );

            janela.setLocationRelativeTo(null);

            janela.setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
            );

            janela.setVisible(true);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                null,
                "Erro na inicialização do KeyPasso:\n"
                    + e.getMessage(),
                "Erro de conexão",
                JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }
}