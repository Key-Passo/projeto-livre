package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.Anotacao;
import util.Conexao;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;

public class AnotacaoDAO {
	public void inserir(Anotacao anotacao) {
	    
	    String sql = "INSERT INTO anotacoes (titulo, texto) VALUES (?, ?)";
	    
	    try {
	        Connection conexao = Conexao.conectar();
	        
	        PreparedStatement stmt = conexao.prepareStatement(sql);
	        
	        stmt.setString(1, anotacao.getTitulo());
	        stmt.setString(2, anotacao.getTexto());
	        
	        stmt.executeUpdate();
	        
	        stmt.close();
	        conexao.close();
	        
	        System.out.println("Anotação salva com sucesso!");
	        
	    } catch (SQLException e) {
	        System.out.println("Erro ao inserir anotação:");
	        e.printStackTrace();
	    }
	}
	
	public ArrayList<Anotacao> listar() {

	    ArrayList<Anotacao> anotacoes = new ArrayList<>();

	    String sql = "SELECT * FROM anotacoes";

	    try {
	        Connection conexao = Conexao.conectar();

	        PreparedStatement stmt = conexao.prepareStatement(sql);

	        ResultSet resultado = stmt.executeQuery();

	        while (resultado.next()) {

	            int id = resultado.getInt("id");

	            String titulo = resultado.getString("titulo");

	            String texto = resultado.getString("texto");

	            Timestamp data = resultado.getTimestamp("data_criacao");

	            Anotacao anotacao = new Anotacao(
	                id,
	                titulo,
	                texto,
	                data.toLocalDateTime()
	            );

	            anotacoes.add(anotacao);
	        }

	        resultado.close();
	        stmt.close();
	        conexao.close();

	    } catch (SQLException e) {
	        System.out.println("Erro ao listar anotações:");
	        e.printStackTrace();
	    }

	    return anotacoes;
	}
	
	public void atualizar(Anotacao anotacao) {

	    String sql = "UPDATE anotacoes SET titulo = ?, texto = ? WHERE id = ?";

	    try {
	        Connection conexao = Conexao.conectar();

	        PreparedStatement stmt = conexao.prepareStatement(sql);

	        stmt.setString(1, anotacao.getTitulo());
	        stmt.setString(2, anotacao.getTexto());
	        stmt.setInt(3, anotacao.getId());

	        int linhasAlteradas = stmt.executeUpdate();

	        if (linhasAlteradas > 0) {
	            System.out.println("Anotação atualizada com sucesso!");
	        } else {
	            System.out.println("Nenhuma anotação encontrada com esse ID.");
	        }

	        stmt.close();
	        conexao.close();

	    } catch (SQLException e) {
	        System.out.println("Erro ao atualizar anotação:");
	        e.printStackTrace();
	    }
	}
	
	public void excluir(int id) {

	    String sql = "DELETE FROM anotacoes WHERE id = ?";

	    try {
	        Connection conexao = Conexao.conectar();

	        PreparedStatement stmt = conexao.prepareStatement(sql);

	        stmt.setInt(1, id);

	        int linhasAlteradas = stmt.executeUpdate();

	        if (linhasAlteradas > 0) {
	            System.out.println("Anotação excluída com sucesso!");
	        } else {
	            System.out.println("Nenhuma anotação encontrada com esse ID.");
	        }

	        stmt.close();
	        conexao.close();

	    } catch (SQLException e) {
	        System.out.println("Erro ao excluir anotação:");
	        e.printStackTrace();
	    }
	}

}
