package com.conexaosql.models;

public class ProdutosModel {
    
    private String nome_produto;
    private int preco_produto;
    private String categoria_produto;
    private int estoque;

    
    public ProdutosModel(String nome_produto, int preco_produto, String categoria_produto, int estoque) {
        this.nome_produto = nome_produto;
        this.preco_produto = preco_produto;
        this.categoria_produto = categoria_produto;
        this.estoque = estoque;
    }


    public String getNome_produto() {
        return nome_produto;
    }


    public void setNome_produto(String nome_produto) {
        this.nome_produto = nome_produto;
    }


    public int getPreco_produto() {
        return preco_produto;
    }


    public void setPreco_produto(int preco_produto) {
        this.preco_produto = preco_produto;
    }


    public String getCategoria_produto() {
        return categoria_produto;
    }


    public void setCategoria_produto(String categoria_produto) {
        this.categoria_produto = categoria_produto;
    }


    public int getEstoque() {
        return estoque;
    }


    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    
}
