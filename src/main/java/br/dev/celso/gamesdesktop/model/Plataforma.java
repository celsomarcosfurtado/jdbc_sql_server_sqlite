package br.dev.celso.gamesdesktop.model;

public class Plataforma {

    private Integer id;
    private String nome;

    public Plataforma(Integer id, String nome){
        this.id = id;
        this.nome = nome;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return this.id + " - " + this.nome;
    }
}
