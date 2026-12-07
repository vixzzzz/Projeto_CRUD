package com.conexaosql.models;

public class ClienteModel {

    private int id_cliente;
    private String nome_cliente;
    private String email_cliente;

    public ClienteModel(int id_cliente, String nome_cliente, String email_cliente) {
        this.id_cliente = id_cliente;
        this.nome_cliente = nome_cliente;
        this.email_cliente = email_cliente;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public String getNome_cliente() {
        return nome_cliente;
    }

    public String getEmail_cliente() {
        return email_cliente;
    }
}
