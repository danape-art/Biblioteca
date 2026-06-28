package com.biblioteca.model;

public class Pessoa {

    protected int id;
    protected String nome;
    protected String cpf;

    public Pessoa() {}

    public Pessoa(int id, String nome, String cpf) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }
}