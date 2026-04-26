package com.conexaosql.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

import com.conexaosql.database.ConexaoDb;
import com.conexaosql.userview.JanelaUserView;

import java.sql.SQLException;

public class LoginDao {


    
    public boolean verificar(String nome, String senha) throws SQLException {

        String sql = "SELECT * FROM usuarios_sistema WHERE nome_usuario = ? AND senha_usuario = ?";


        try (Connection conn = ConexaoDb.conectar()) {

            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, nome);
                pstmt.setString(2, senha);

               
                try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "Login bem-sucedido!");
                    return true;
                } else {
                    JOptionPane.showMessageDialog(null, "Nome de usuario ou senha incorretos.");
                    return false;
                }
            } catch (Exception error) {
                JOptionPane.showMessageDialog(null, "Erro ao verificar login: " + error.getMessage());
            }
                
            }
        }
        return false;
}
}
