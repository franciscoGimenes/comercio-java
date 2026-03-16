package dev.francisco.comercio.repository;

import dev.francisco.comercio.model.Categoria;

import javax.swing.*;
import java.util.List;
import java.util.Vector;

public class CategoriaCollectionRepository {

    private static List<Categoria> categorias;

    static {

        categorias = new Vector<>();

        Categoria eletronicos = new Categoria(1L,"Eletrônicos");
        Categoria celulares = new Categoria(2L,"Celulares");
        Categoria Livros = new Categoria(3L,"Livros");

        categorias.add(eletronicos);
        categorias.add(celulares);
        categorias.add(Livros);
    }

    public static List<Categoria> findAll() {
        return categorias;
    }

    public static Categoria findById(Long id) {
        return categorias.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static List<Categoria> findByNome(String nome) {
        return categorias.stream()
                .filter(c -> c.getNome().toLowerCase().contains(nome.toLowerCase()))
                .toList();
    }

    public static Categoria save(Categoria categoria) {
        if (!categorias.contains(categoria)) {
            categoria.setId((long) (categorias.size() + 1));
            categorias.add(categoria);
            // JOptionPane.showMessageDialog(null, "Categoria salva com sucesso!");
            return categoria;
        }else {
            JOptionPane.showMessageDialog(null, "Categoria já existe!");
            return null;
        }

    }

}
