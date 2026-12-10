package config;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import util.Conexao;

public class InicializadorBanco {

    private final ConfiguracaoInicial config;

    public InicializadorBanco(ConfiguracaoInicial config) {
        this.config = config;
        
        
    }

    public boolean bancoExiste() throws SQLException {

        String sql = """
                SELECT SCHEMA_NAME
                FROM INFORMATION_SCHEMA.SCHEMATA
                WHERE SCHEMA_NAME = ?
                """;

        try (Connection conn = Conexao.conectarServidor(config);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "keypasso");

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void criarBanco() throws SQLException {

        String sql = """
                CREATE DATABASE IF NOT EXISTS keypasso
                CHARACTER SET utf8mb4
                COLLATE utf8mb4_unicode_ci
                """;

        try (Connection conn = Conexao.conectarServidor(config);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.executeUpdate();

            System.out.println("Banco keypasso criado com sucesso!");
        }
    }
    
    public boolean prepararBanco(boolean autorizarCriacao)
            throws SQLException {

        if (bancoExiste()) {
            System.out.println("Banco keypasso encontrado!");
            return true;
        }

        if (!autorizarCriacao) {
            System.out.println("Criacao do banco nao autorizada.");
            return false;
        }

        criarBanco();

        return bancoExiste();
    }
    
    public boolean tabelaExiste() throws SQLException {

        String sql = """
                SELECT TABLE_NAME
                FROM INFORMATION_SCHEMA.TABLES
                WHERE TABLE_SCHEMA = ?
                AND TABLE_NAME = ?
                AND TABLE_TYPE = 'BASE TABLE'
                """;

        try (Connection conn = Conexao.conectarServidor(config);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "keypasso");
            stmt.setString(2, "anotacoes");

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }
    
    public void criarTabela() throws SQLException {

        String sql = """
                CREATE TABLE IF NOT EXISTS keypasso.anotacoes (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    titulo VARCHAR(100) NOT NULL,
                    texto TEXT,
                    data_criacao DATETIME DEFAULT CURRENT_TIMESTAMP,
                    categoria VARCHAR(50) DEFAULT 'Outros',
                    favorito TINYINT(1) DEFAULT 0
                )
                """;

        try (Connection conn = Conexao.conectarServidor(config);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.executeUpdate();

            System.out.println("Tabela anotacoes criada com sucesso!");
        }
    }
    
    public boolean prepararTabela(boolean autorizarCriacao)
            throws SQLException {

        if (tabelaExiste()) {
            System.out.println("Tabela anotacoes encontrada!");
            return true;
        }

        if (!autorizarCriacao) {
            System.out.println("Criacao da tabela nao autorizada.");
            return false;
        }

        criarTabela();

        return tabelaExiste();
    }
}