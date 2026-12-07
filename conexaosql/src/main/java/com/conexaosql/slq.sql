-- O aplicativo cria estas tabelas automaticamente no arquivo dbhouse.sqlite.
CREATE TABLE IF NOT EXISTS usuarios_sistema (
    id_usuario INTEGER PRIMARY KEY AUTOINCREMENT,
    nome_usuario VARCHAR(100) NOT NULL UNIQUE,
    senha_usuario VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS clientes (
    id_cliente INTEGER PRIMARY KEY AUTOINCREMENT,
    nome_cliente VARCHAR(150) NOT NULL,
    email_cliente VARCHAR(150) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS produtos (
    id_produto INTEGER PRIMARY KEY AUTOINCREMENT,
    nome_produto VARCHAR(150) NOT NULL,
    preco_produto INTEGER NOT NULL,
    categoria_produto VARCHAR(100),
    estoque INTEGER DEFAULT 0
);