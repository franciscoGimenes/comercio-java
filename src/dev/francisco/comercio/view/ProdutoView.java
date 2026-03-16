package dev.francisco.comercio.view;

import dev.francisco.comercio.model.Produto;
import dev.francisco.comercio.repository.ProdutoCollectionRepository;

import javax.swing.*;


public class ProdutoView {

    public static Produto select(){

        Produto ret = (Produto) JOptionPane.showInputDialog(
                null,
                "Selecione um produto:",
                "Produtos",
                JOptionPane.QUESTION_MESSAGE,
                null,
                ProdutoCollectionRepository.findAll().toArray(),
                1
        );
        return ret;


    }
    
}
