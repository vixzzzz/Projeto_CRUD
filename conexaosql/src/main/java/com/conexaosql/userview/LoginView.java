package com.conexaosql.userview;

import javax.swing.JOptionPane;

import com.conexaosql.dao.LoginDao;

public class LoginView {

    public void login(String[] args) throws Exception {

    LoginDao logar = new LoginDao();
    JanelaUserView janelaUser = new JanelaUserView();

    while (true) {
    
    String nome = JOptionPane.showInputDialog(null, "Digite o nome do usuario: ");

    if (nome == null) {
        break;
    }

    String senha = JOptionPane.showInputDialog(null, "Digite a senha do usuario: ");

    if (senha == null) {
        break;
    }

    if (!logar.verificar(nome, senha)) {
        continue;
        
    } else {

        janelaUser.JanelaUserLogado(nome);
        break;

    }
}


}
}

