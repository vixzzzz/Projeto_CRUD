package com.conexaosql.userview;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;

import com.conexaosql.dao.ClientesPesquisaDao;
import com.conexaosql.dao.LoginDao;



public class JanelaUserView {

    public void JanelaUserLogado (String nome) {

    JFrame janela = new JFrame();
    JButton botaocadastro = new JButton("Cadastrar Cliente");
    JButton botaopesquisar = new JButton("Pesquisar Clientes");

    


    botaocadastro.setBounds(10, 80, 200, 40);
    botaopesquisar.setBounds(10, 160, 200, 40);

    botaocadastro.addActionListener(e -> {
        CadastroClienteView cadastroClienteView = new CadastroClienteView();
        try {
            cadastroClienteView.cadastroviewcliente(null);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(janela, "Erro ao abrir a janela de cadastro: " + ex.getMessage());
        }
    });

    botaopesquisar.addActionListener(e -> {
            PesquisarClienteView pesquisaClienteView = new PesquisarClienteView();
            try {
                pesquisaClienteView.pesquisarclienteview(null);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(janela, "Erro ao abrir a janela de pesquisa: " + ex.getMessage());
            }
        });
    

    janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    janela.setTitle("Bem Vindo ao Sistema Genereico De Gestao!");
    janela.setLayout(null);

    janela.setBounds(400, 400, 600, 400);

    janela.getContentPane().setBackground(java.awt.Color.ORANGE);


    JLabel labelentrou = new JLabel("Bem Vindo : " + nome + "!");
    JLabel labeloquedeseja = new JLabel("O que deseja hoje?");

    labelentrou.setBounds(10, 10, 400, 30);
    labeloquedeseja.setBounds(10, 40, 400, 30);



    janela.add(labelentrou);
    janela.add(labeloquedeseja);
    janela.add(botaocadastro);
    janela.add(botaopesquisar);



    janela.setVisible(true);



    
    
}
}
