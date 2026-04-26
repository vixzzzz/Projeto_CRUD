package com.conexaosql.userview;


import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

import com.conexaosql.dao.ClientesCadastroDao;

public class CadastroClienteView {

    public void cadastroviewcliente (String[] args) throws Exception {

        int parar = 0;

        while (true) {    

            JOptionPane.showMessageDialog(null, "Bem Vindo ao Sistema de Cadastro de Clientes!");

            ClientesCadastroDao.cadastro(args);

            String perguntasequerparar = JOptionPane.showInputDialog(null, "Deseja cadastrar outro cliente? (1 - Sim / 2 - Nao)");

            parar = Integer.parseInt(perguntasequerparar);
            

            if (parar == 1) {
                continue;
            } else if (parar == 2) {
                JOptionPane.showMessageDialog(null, "Encerrando o programa...");
                break;
            }
        }
}
    
}
