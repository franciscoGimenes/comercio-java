package dev.francisco.comercio.model;

import java.util.Objects; // importa a classe Objects para usar os métodos equals e hashCode

public class Categoria { // define a classe Categoria
    private Long id; // atributo id do tipo Long
    private String nome; // atributo nome do tipo String

    public Categoria() {
    }
    public Categoria(String nome) {
        this.setNome(nome);
    }

    public Categoria(Long id, String nome) {
        this.setId(id);
        this.setNome(nome);
    }


    public Long getId() {
        return id;
    }

    public Categoria setId(Long id) {
        this.id = id;
        return this;
    }

    public String getNome() {
        return nome;
    }

    public Categoria setNome(String nome) {
        this.nome = nome;
        return this;
    }

    @Override
    public String toString() {
        return getNome().toUpperCase();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Categoria categoria = (Categoria) o;
        return Objects.equals(getNome(), categoria.getNome());
    }
    @Override
    public int hashCode() {
        return Objects.hash(getNome());
    }

}
