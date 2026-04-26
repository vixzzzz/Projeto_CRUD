package com.conexaosql.userview;

import javax.swing.JOptionPane;

import com.conexaosql.dao.UsuarioCadastroDao;

public class CadastroUsuarioView {
    
    public void cadastroviewusuario (String[] args) throws Exception {

        int parar = 0;
        
        while (true) {

        UsuarioCadastroDao.cadastrouser(args);

        parar = Integer.parseInt(JOptionPane.showInputDialog(null, "Deseja cadastrar outro usuario? (1 - Sim / 2 - Nao)"));

        if (parar == 1) {
            continue;
        } else if (parar == 2) {
            JOptionPane.showMessageDialog(null, "Encerrando o programa...");
            break;
        }




    }
}
}

