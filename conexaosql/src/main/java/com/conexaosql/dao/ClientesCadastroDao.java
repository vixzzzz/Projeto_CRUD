package com.conexaosql.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;
import java.sql.SQLException;

import javax.swing.JOptionPane;

import com.conexaosql.database.ConexaoDb;



public class ClientesCadastroDao {


    public static void cadastro(String[] args) {

        String sql = null;

            JOptionPane.showMessageDialog(null, "Cadastro De Cliente");
            String nome = JOptionPane.showInputDialog(null, "Digite o nome do cliente: ");

            if (nome == null) {
                return;
            }

            String email = JOptionPane.showInputDialog(null, "Digite um email: ");
           
            if (email == null) {
                return;
            }

        try (Connection conn = ConexaoDb.conectar()) {

            if (email.length() > 0 ) {
                sql = "INSERT INTO clientes (nome_cliente, email_cliente) VALUES (?,?)";
            } else {
                JOptionPane.showMessageDialog(null, "O email é obrigatório.");
                return;
            }
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            pstmt.setString(2, email);

            pstmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso!");
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar cliente: " + error.getMessage());
        }

        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco de dados: " + error.getMessage());
        }
    
}
}
    