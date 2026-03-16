package dev.francisco.comercio;

import dev.francisco.comercio.model.Categoria;
import dev.francisco.comercio.model.Produto;
import dev.francisco.comercio.repository.CategoriaCollectionRepository;
import dev.francisco.comercio.repository.ProdutoCollectionRepository;
import dev.francisco.comercio.view.CategoriaView;
import dev.francisco.comercio.view.Opcao;
import dev.francisco.comercio.view.OpcaoView;
import dev.francisco.comercio.view.ProdutoView;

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

    }

    private static void cadastrarProduto() {
        Produto produto = ProdutoView.form();
        ProdutoCollectionRepository.save(produto);
        ProdutoView.sucesso(produto);
    }

    private static void consultarProdutoPorCategoria() {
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
