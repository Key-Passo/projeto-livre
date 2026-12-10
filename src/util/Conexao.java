package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import config.ConfiguracaoInicial;

public class Conexao {

    public static Connection conectarServidor(
            ConfiguracaoInicial config) throws SQLException {

        String url = "jdbc:mysql://" 
                + config.getEndereco()
                + ":" + config.getPorta() + "/";

        return DriverManager.getConnection(
                url,
                config.getUsuario(),
                config.getSenha()
        );
    }

    public static Connection conectar(
            ConfiguracaoInicial config) throws SQLException {

        String url = "jdbc:mysql://"
                + config.getEndereco()
                + ":" + config.getPorta() + "/keypasso";

        return DriverManager.getConnection(
                url,
                config.getUsuario(),
                config.getSenha()
        );
    }
}