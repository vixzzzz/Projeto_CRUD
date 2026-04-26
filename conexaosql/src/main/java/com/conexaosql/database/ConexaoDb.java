package com.conexaosql.database;
import java.sql.Connection;
import java.sql.DriverManager;  
import java.sql.SQLException;

public class ConexaoDb {
    
        public static String URL = "jdbc:postgresql://localhost:5432/dbhouse";
        public static String user = "postgres";
        public static String password = "12345678";

        public static Connection conectar() throws SQLException {
            return DriverManager.getConnection(URL, user, password);
        }

    }

