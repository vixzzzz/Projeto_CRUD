package com.conexaosql.main;


import java.util.Scanner;
import javax.swing.JOptionPane;

import com.conexaosql.dao.LoginDao;
import com.conexaosql.dao.UsuarioCadastroDao;
import com.conexaosql.userview.CadastroClienteView;
import com.conexaosql.userview.CadastroUsuarioView;
import com.conexaosql.userview.LoginView;


public class Main {

    public static void main(String[] args) throws Exception {

        CadastroClienteView cadastrar = new CadastroClienteView();
        LoginView logar = new LoginView();
        CadastroUsuarioView cadastrouser = new CadastroUsuarioView();   

        String opcao = JOptionPane.showInputDialog(null, "Escolha uma opcao: \n1 - Cadastrar Usuario \n2 - Fazer Login");

        if (opcao == null) {
            return;
        }

        switch (opcao) {

            case "1":
                
                cadastrouser.cadastroviewusuario(args);

            break;


          case "2":
                
                logar.login(args);

            break;
}

}
}

