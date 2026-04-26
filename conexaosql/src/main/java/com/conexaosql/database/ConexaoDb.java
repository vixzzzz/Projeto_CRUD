package com.conexaosql.database;
import java.sql.Connection;
import java.sql.DriverManager;  
import java.sql.SQLException;

public class ConexaoDb {
    
        public static String URL = "jdbc:postgresql://localhost:5432/dbhouse";
        public static String user = "seu_user";
        public static String password = "sua_senha";

        public static Connection conectar() throws SQLException {
            return DriverManager.getConnection(URL, user, password);
        }

    }

