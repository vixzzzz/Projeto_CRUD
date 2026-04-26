package com.conexaosql.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;
import java.sql.SQLException;

import javax.swing.JOptionPane;

import com.conexaosql.database.ConexaoDb;



public class UsuarioCadastroDao {

    static final int TAMMIN_SENHA = 8;

    public static void cadastrouser(String[] args) throws Exception {

        String sql = null;

            JOptionPane.showMessageDialog(null, "Cadastro De Usuario");
            String nome = JOptionPane.showInputDialog(null, "Digite o nome do usuario: ");

            if (nome == null) {
                return;
            }

            String senha = JOptionPane.showInputDialog(null, "Digite uma senha: ");
           
            if (senha == null) {
                return;
            }

        try (Connection conn = ConexaoDb.conectar()) {

            if (senha.length() >= TAMMIN_SENHA) {
                sql = "INSERT INTO usuarios_sistema (nome_usuario, senha_usuario) VALUES (?,?)";
            } else {
                JOptionPane.showMessageDialog(null, "A senhe deve conter no mínimo " + TAMMIN_SENHA + " caracteres. ");
                return;
            }
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            pstmt.setString(2, senha);  
        
            pstmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Usuario cadastrado com sucesso!");
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar usuario: " + error.getMessage());
        } 
    } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco de dados: " + error.getMessage());
        }

        }    
    }
       