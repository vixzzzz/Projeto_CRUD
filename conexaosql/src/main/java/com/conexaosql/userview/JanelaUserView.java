package com.conexaosql.userview;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import com.conexaosql.dao.ClientesExcluirDao;
import com.conexaosql.dao.ClientesPesquisaDao;
import com.conexaosql.dao.LoginDao;
import com.conexaosql.models.ClienteModel;


public class JanelaUserView {

    public void JanelaUserLogado (String nome) {

    JFrame janela = new JFrame();
    JPanel fundo = criarPainelDeFundo();
    JButton botaocadastro = new JButton("Cadastrar Cliente");
    JButton botaopesquisar = new JButton("Pesquisar Clientes");
    JButton botaoexcluir = new JButton("Excluir Cliente");

    


    botaocadastro.setBounds(10, 80, 200, 40);
    botaopesquisar.setBounds(10, 160, 200, 40);
    botaoexcluir.setBounds(10, 240, 200, 40);

    botaopesquisar.addActionListener(e -> {
            PesquisarClienteView pesquisaClienteView = new PesquisarClienteView();
            try {
                pesquisaClienteView.pesquisarclienteview(null);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(janela, "Erro ao abrir a janela de pesquisa: " + ex.getMessage());
            }
        });

    JLabel labelclientes = new JLabel("Clientes cadastrados");
    labelclientes.setForeground(Color.WHITE);
    labelclientes.setFont(labelclientes.getFont().deriveFont(Font.BOLD, 18f));
    labelclientes.setBounds(230, 45, 340, 30);

    DefaultTableModel modeloClientes = new DefaultTableModel(
            new Object[] { "ID", "Nome", "E-mail" }, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    JTable tabelaClientes = new JTable(modeloClientes);
    tabelaClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    tabelaClientes.getColumnModel().getColumn(0).setPreferredWidth(40);
    tabelaClientes.getColumnModel().getColumn(1).setPreferredWidth(120);
    tabelaClientes.getColumnModel().getColumn(2).setPreferredWidth(150);
    JScrollPane listaClientes = new JScrollPane(tabelaClientes);
    listaClientes.setBounds(230, 80, 340, 270);

    botaocadastro.addActionListener(e -> {
        CadastroClienteView cadastroClienteView = new CadastroClienteView();
        try {
            cadastroClienteView.cadastroviewcliente(null);
            atualizarListaClientes(modeloClientes, janela);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(janela, "Erro ao abrir a janela de cadastro: " + ex.getMessage());
        }
    });

    botaoexcluir.addActionListener(e -> {
        int linhaSelecionada = tabelaClientes.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(janela, "Selecione um cliente para excluir.");
            return;
        }

        int linhaModelo = tabelaClientes.convertRowIndexToModel(linhaSelecionada);
        int id_cliente = (Integer) modeloClientes.getValueAt(linhaModelo, 0);
        String nome_cliente = (String) modeloClientes.getValueAt(linhaModelo, 1);
        int confirmacao = JOptionPane.showConfirmDialog(
                janela,
                "Deseja excluir o cliente " + nome_cliente + "?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                int clientesExcluidos = ClientesExcluirDao.excluirCliente(id_cliente);
                if (clientesExcluidos > 0) {
                    JOptionPane.showMessageDialog(janela, "Cliente excluído com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(janela, "O cliente selecionado não foi encontrado.");
                }
                atualizarListaClientes(modeloClientes, janela);
            } catch (SQLException error) {
                JOptionPane.showMessageDialog(janela, "Erro ao excluir cliente: " + error.getMessage());
            }
        }
    });


    janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    janela.setTitle("Bem Vindo ao Sistema De Gestao!");
    janela.setLayout(null);

    janela.setBounds(400, 400, 600, 400);

    JLabel labelentrou = new JLabel("Bem Vindo : " + nome + "!");
    JLabel labeloquedeseja = new JLabel("O que deseja hoje?");
    labelentrou.setForeground(Color.WHITE);
    labelentrou.setFont(labelentrou.getFont().deriveFont(Font.BOLD, 20f));
    labeloquedeseja.setForeground(Color.WHITE);
    labeloquedeseja.setFont(labeloquedeseja.getFont().deriveFont(Font.BOLD, 16f));

    labelentrou.setBounds(10, 10, 400, 30);
    labeloquedeseja.setBounds(10, 40, 400, 30);



    fundo.add(labelentrou);
    fundo.add(labeloquedeseja);
    fundo.add(labelclientes);
    fundo.add(botaocadastro);
    fundo.add(botaopesquisar);
    fundo.add(botaoexcluir);
    fundo.add(listaClientes);
    janela.setContentPane(fundo);
    atualizarListaClientes(modeloClientes, janela);



    janela.setVisible(true);



    
    
}

    private void atualizarListaClientes(DefaultTableModel modeloClientes, JFrame janela) {
        try {
            List<ClienteModel> clientes = ClientesPesquisaDao.listarClientes();
            modeloClientes.setRowCount(0);
            for (ClienteModel cliente : clientes) {
                modeloClientes.addRow(new Object[] {
                        cliente.getId_cliente(),
                        cliente.getNome_cliente(),
                        cliente.getEmail_cliente()
                });
            }
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(janela, "Erro ao listar clientes: " + error.getMessage());
        }
    }

    private JPanel criarPainelDeFundo() {
        URL imagemUrl = JanelaUserView.class.getResource("/userview-background.jpg");
        if (imagemUrl == null) {
            throw new IllegalStateException("Não foi encontrada a imagem de fundo da janela.");
        }

        BufferedImage imagem;
        try {
            imagem = ImageIO.read(imagemUrl);
        } catch (IOException error) {
            throw new IllegalStateException("Não foi possível carregar a imagem de fundo da janela.", error);
        }
        if (imagem == null) {
            throw new IllegalStateException("O arquivo de fundo não é uma imagem compatível.");
        }

        return new JPanel(null) {
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                double escala = Math.max(
                        getWidth() / (double) imagem.getWidth(),
                        getHeight() / (double) imagem.getHeight());
                int largura = (int) Math.ceil(imagem.getWidth() * escala);
                int altura = (int) Math.ceil(imagem.getHeight() * escala);

                Graphics2D graphics2D = (Graphics2D) graphics.create();
                try {
                    graphics2D.setRenderingHint(
                            RenderingHints.KEY_INTERPOLATION,
                            RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                    graphics2D.drawImage(
                            imagem,
                            (getWidth() - largura) / 2,
                            (getHeight() - altura) / 2,
                            largura,
                            altura,
                            this);
                } finally {
                    graphics2D.dispose();
                }
            }
        };
    }
}
