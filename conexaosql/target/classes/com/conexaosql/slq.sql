-- 1. Criar o Banco de Dados (Execute este comando primeiro ou crie manualmente via pgAdmin)
-- CREATE DATABASE dbhouse;

-- 2. Conecte-se ao banco dbhouse e execute os comandos abaixo:

-- Tabela para os usuários que acessam o sistema (Utilizada no LoginDao e UsuarioCadastroDao)
CREATE TABLE IF NOT EXISTS usuarios_sistema (
    id_usuario SERIAL PRIMARY KEY,
    nome_usuario VARCHAR(100) NOT NULL UNIQUE,
    senha_usuario VARCHAR(255) NOT NULL -- Recomendado tamanho maior para futuros hashes de senha
);

-- Tabela para os clientes (Utilizada no ClientesCadastroDao e ClientesPesquisaDao)
CREATE TABLE IF NOT EXISTS clientes (
    id_cliente SERIAL PRIMARY KEY,
    nome_cliente VARCHAR(150) NOT NULL,
    email_cliente VARCHAR(150) NOT NULL UNIQUE
);

-- Tabela para os produtos (Baseada no seu ProdutosModel.java)
CREATE TABLE IF NOT EXISTS produtos (
    id_produto SERIAL PRIMARY KEY,
    nome_produto VARCHAR(150) NOT NULL,
    preco_produto INTEGER NOT NULL, -- No seu Model está como int, mas para dinheiro o ideal seria NUMERIC ou DECIMAL
    categoria_produto VARCHAR(100),
    estoque INTEGER DEFAULT 0
);