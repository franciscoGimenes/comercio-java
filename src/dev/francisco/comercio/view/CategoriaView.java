package dev.francisco.comercio.view;

import dev.francisco.comercio.model.Categoria;
import dev.francisco.comercio.repository.CategoriaCollectionRepository;

import javax.swing.*;

public class CategoriaView {

    static CategoriaCollectionRepository repository;

    public static Categoria select(Categoria categoria){

        Categoria ret = (Categoria) JOptionPane.showInputDialog(
                null,
                "Selecione uma categoria:",
                "Categorias",
                JOptionPane.QUESTION_MESSAGE,
                null,
                repository.findAll().toArray(),
                categoria == null ? 1 : categoria
        );
        return ret;
    }

    public void sucesso(){
        JOptionPane.showMessageDialog(null, "Categoria salva com sucesso!");
    }
    public void sucesso(Categoria categoria){
        JOptionPane.showMessageDialog(null, "Categoria " + categoria.getNome() +" salva com sucesso!");
    }
    public static Categoria form(){
        String nome = JOptionPane.showInputDialog(null, "Digite o nome da categoria:");
        return new Categoria().setNome(nome);
    }

    /*
     public static void main(String[] args) {
         repository = new CategoriaCollectionRepository();
         CategoriaView view = new CategoriaView();
         Categoria categoria = view.form();
         repository.save(categoria);
         view.sucesso(categoria);
     } */
}
