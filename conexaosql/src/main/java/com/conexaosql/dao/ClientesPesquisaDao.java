package com.conexaosql.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import com.conexaosql.database.ConexaoDb;
import com.conexaosql.models.ClienteModel;

public  class ClientesPesquisaDao {

    public static List<ClienteModel> listarClientes() throws SQLException {
        String sql = "SELECT id_cliente, nome_cliente, email_cliente FROM clientes ORDER BY nome_cliente";
        List<ClienteModel> clientes = new ArrayList<>();

        try (Connection conn = ConexaoDb.conectar();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                clientes.add(new ClienteModel(
                        rs.getInt("id_cliente"),
                        rs.getString("nome_cliente"),
                        rs.getString("email_cliente")));
            }
        }

        return clientes;
    }
    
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

