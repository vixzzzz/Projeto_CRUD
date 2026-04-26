package com.conexaosql.userview;

import javax.swing.JOptionPane;

import com.conexaosql.dao.ClientesPesquisaDao;

public class PesquisarClienteView {

    ClientesPesquisaDao pesquisar = new ClientesPesquisaDao();
    
    public void pesquisarclienteview (String[] args) throws Exception {

        JOptionPane.showMessageDialog(null, "Digite o nome do cliente que deseja pesquisar: ");
        String nome = JOptionPane.showInputDialog(null, "Nome do cliente: ");

        ClientesPesquisaDao.pesquisarClientes(nome);


    }
}
