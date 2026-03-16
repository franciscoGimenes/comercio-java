package dev.francisco.comercio;

import dev.francisco.comercio.model.Categoria;
import dev.francisco.comercio.model.Produto;
import dev.francisco.comercio.repository.CategoriaCollectionRepository;
import dev.francisco.comercio.repository.ProdutoCollectionRepository;
import dev.francisco.comercio.view.CategoriaView;
import dev.francisco.comercio.view.Opcao;
import dev.francisco.comercio.view.OpcaoView;
import dev.francisco.comercio.view.ProdutoView;

import javax.swing.*;
import java.util.List;

public class App {
    public static void main(String[] args) {

        Opcao opcao = null;

        do {
            opcao = OpcaoView.select();
            switch (opcao){
                case CADASTRAR_CATEGORIA -> cadastrarCategoria();
                case CADASTRAR_PRODUTO -> cadastrarProduto();
                case ALTERAR_PRODUTO -> alterarProduto();
                case CONSULTAR_PRODUTO_POR_ID -> consultarProdutoPorId();
                case CONSULTAR_PRODUTO_POR_CATEGORIA -> consultarProdutoPorCategoria();
                case ENCERRAR_SISTEMA -> encerrarSistema();
            }

        }while(opcao != Opcao.ENCERRAR_SISTEMA);

    }

    private static void encerrarSistema() {
        System.exit(0);
    }

    private static void consultarProdutoPorId() {
        Long id = 0L;
        do {
            try {
                id = Long.parseLong(JOptionPane.showInputDialog(null, "Digite o ID do produto:"));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "ID inválido! Digite um número inteiro.");
            }
        } while (id <= 0);

        Produto p = ProdutoCollectionRepository.findById(id);
        if (p != null) {
            ProdutoView.show(p);
        } else {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
        }
    }

    private static void cadastrarProduto() {
        Produto produto = ProdutoView.form();
        ProdutoCollectionRepository.save(produto);
        ProdutoView.sucesso(produto);
    }

    private static void consultarProdutoPorCategoria() {
        Categoria categoria = CategoriaView.select(null);
        List<Produto> produtos = ProdutoCollectionRepository.findByCategoria(categoria);
        if (produtos.size() == 0)
            JOptionPane.showMessageDialog(null, "Nenhum produto encontrado para a categoria " + categoria.getNome() + "!");
        produtos.forEach(System.out::println);
        produtos.forEach(ProdutoView::show);
    }

    private static void alterarProduto() {
        Produto produto = ProdutoView.select();
        ProdutoView.update(produto);
    }

    private static void cadastrarCategoria() {
        CategoriaView view = new CategoriaView();
        Categoria categoria = view.form();
        CategoriaCollectionRepository.save(categoria);
        view.sucesso(categoria);
    }

}
