package com.conexaosql.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JOptionPane;

import com.conexaosql.database.ConexaoDb;

public  class ClientesPesquisaDao {
    
    public static void pesquisarClientes(String nome) throws Exception {
       
        String sql = "SELECT * FROM clientes WHERE nome_cliente LIKE ?";

        try (Connection conn = ConexaoDb.conectar()) {


            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, "%" + nome + "%");

                pstmt.executeQuery();

                try (ResultSet rs = pstmt.executeQuery()) {

                    while (rs.next()) {
                        String nomeCliente = rs.getString("nome_cliente");
                        String emailCliente = rs.getString("email_cliente");

                        JOptionPane.showMessageDialog(null, "Nome: " + nomeCliente + "\nEmail: " + emailCliente);
                        
                        
                    }
 
                } catch (SQLException error) {
                    System.out.println("Erro ao processar resultados: " + error.getMessage());
                } 
            } catch (Exception error) {
                    System.out.println("Erro inesperado: " + error.getMessage());
                } 
            }
        }


    }

