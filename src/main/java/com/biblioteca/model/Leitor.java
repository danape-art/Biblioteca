package com.biblioteca.model;

public class Leitor extends Pessoa {

    private String email;
    private String telefone;

    public Leitor(int id, String nome, String cpf, String email, String telefone) {
        super(id, nome, cpf);
        this.email = email;
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }
}