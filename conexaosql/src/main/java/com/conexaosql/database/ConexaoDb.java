package com.conexaosql.database;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoDb {
    private static final String DATABASE_FILE = "dbhouse.sqlite";
    private static volatile boolean schemaInitialized;

    public static Connection conectar() throws SQLException {
        Path databasePath = getDatabasePath();
        Connection connection = DriverManager.getConnection("jdbc:sqlite:" + databasePath);
        try {
            initializeSchema(connection);
            return connection;
        } catch (SQLException error) {
            try {
                connection.close();
            } catch (SQLException closeError) {
                error.addSuppressed(closeError);
            }
            throw error;
        }
    }

    private static Path getDatabasePath() throws SQLException {
        if (Boolean.getBoolean("conexaosql.portable")) {
            String command = ProcessHandle.current().info().command()
                    .orElseThrow(() -> new SQLException("Não foi possível localizar o executável portátil."));
            Path executable = Path.of(command).toAbsolutePath();
            Path executableDirectory = executable.getParent();
            if (executableDirectory == null) {
                throw new SQLException("Não foi possível localizar a pasta do executável portátil.");
            }
            return executableDirectory.resolve(DATABASE_FILE);
        }

        return Path.of(System.getProperty("user.dir")).toAbsolutePath().resolve(DATABASE_FILE);
    }

    private static void initializeSchema(Connection connection) throws SQLException {
        if (schemaInitialized) {
            return;
        }

        synchronized (ConexaoDb.class) {
            if (schemaInitialized) {
                return;
            }

            try (Statement statement = connection.createStatement()) {
                statement.executeUpdate(
                        "CREATE TABLE IF NOT EXISTS usuarios_sistema ("
                                + "id_usuario INTEGER PRIMARY KEY AUTOINCREMENT, "
                                + "nome_usuario TEXT NOT NULL UNIQUE, "
                                + "senha_usuario TEXT NOT NULL)");
                statement.executeUpdate(
                        "CREATE TABLE IF NOT EXISTS clientes ("
                                + "id_cliente INTEGER PRIMARY KEY AUTOINCREMENT, "
                                + "nome_cliente TEXT NOT NULL, "
                                + "email_cliente TEXT NOT NULL UNIQUE)");
                statement.executeUpdate(
                        "CREATE TABLE IF NOT EXISTS produtos ("
                                + "id_produto INTEGER PRIMARY KEY AUTOINCREMENT, "
                                + "nome_produto TEXT NOT NULL, "
                                + "preco_produto INTEGER NOT NULL, "
                                + "categoria_produto TEXT, "
                                + "estoque INTEGER DEFAULT 0)");
            }
            schemaInitialized = true;
        }
    }
}

