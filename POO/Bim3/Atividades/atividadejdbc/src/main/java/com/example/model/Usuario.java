package com.example.model;

public class Usuario {

    private Integer id;
    private String nome;
    private String email;
    private Integer idade;

    public Usuario() {}

    public Usuario(String nome, String email, Integer idade) {
        this(null, nome, email, idade);
    }

    public Usuario(Integer id, String nome, String email, Integer idade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public Integer getId()      { return id; }
    public String getNome()     { return nome; }
    public String getEmail()    { return email; }
    public Integer getIdade()   { return idade; }

    public void setId(Integer id)       { this.id = id; }
    public void setNome(String nome)    { this.nome = nome; }
    public void setEmail(String email)  { this.email = email; }
    public void setIdade(Integer idade) { this.idade = idade; }

    @Override
    public String toString() {
        return String.format(
                "Usuario{id=%d, nome='%s', email='%s', idade=%d}",
                id, nome, email, idade
        );
    }
}
