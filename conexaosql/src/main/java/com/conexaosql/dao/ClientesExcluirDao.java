package com.conexaosql.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.conexaosql.database.ConexaoDb;

public class ClientesExcluirDao {

    public static int excluirCliente(int id_cliente) throws SQLException {
        String sql = "DELETE FROM clientes WHERE id_cliente = ?";

        try (Connection conn = ConexaoDb.conectar();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id_cliente);
            return pstmt.executeUpdate();
        }
    }
}
