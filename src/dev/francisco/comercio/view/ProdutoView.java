package dev.francisco.comercio.view;

import dev.francisco.comercio.model.Categoria;
import dev.francisco.comercio.model.Produto;
import dev.francisco.comercio.repository.ProdutoCollectionRepository;

import javax.swing.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;


public class ProdutoView {

    public static Produto select() {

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

    public static Produto form() {
        Categoria categoria = null;

        do {
            categoria = CategoriaView.select(null);
        } while (categoria == null);

        String nome = "";

        do {
            nome = JOptionPane.showInputDialog(null, "Digite o nome do produto:");
            if (nome.length() < 3) {
                JOptionPane.showMessageDialog(null, "O nome do produto deve conter pelo menos 3 caracteres!");
            }
        } while (nome == null || nome.isBlank() || nome.equals(""));

        String descricao = "";

        do {
            descricao = JOptionPane.showInputDialog(null, "Digite a descrição do produto:");
            if (descricao.length() < 5) {
                JOptionPane.showMessageDialog(null, "A descrição do produto deve conter pelo menos 15 caracteres!");
            }
        } while (descricao.equals(""));

        double p = 0;

        do {
            try {
                p = Double.parseDouble(JOptionPane.showInputDialog(null, "Digite o preço do produto:"));
            } catch (NumberFormatException e) {
                p = 0;
            }
            if (p <= 0) {
                JOptionPane.showMessageDialog(null, "O preço do produto deve ser maior que zero!");
            }
        } while (p <= 0);

        BigDecimal preco = BigDecimal.valueOf(p);

        Produto ret = new Produto()
                .setCategoria(categoria)
                .setNome(nome)
                .setDescricao(descricao)
                .setPreco(BigDecimal.valueOf(p))
                .setDataCadastro(LocalDateTime.now());

        return ret;
    }

    public static void update(Produto produto) {

        Categoria categoria = null;

        do {
            categoria = CategoriaView.select(produto.getCategoria());
            produto.setCategoria(categoria);
        } while (categoria == null);

        String nome = "";

        do {
            nome = JOptionPane.showInputDialog("Nome do Produto", produto.getNome());

            if (nome.length() < 3)
                JOptionPane.showMessageDialog(null, "O nome do porduto precisa ter no mínimo 3 digitos");

            produto.setNome(nome);

        } while (nome.equals(""));

        String descricao = "";

        do {
            descricao = JOptionPane.showInputDialog("Descrição do Produto", produto.getDescricao());

            if (descricao.length() < 5)
                JOptionPane.showMessageDialog(null, "A descrição do porduto precisa ter no mínimo 5 digitos");

            produto.setDescricao(descricao);
        } while (descricao.equals(""));

        double p = 0;

        do {

            try {
                p = Double.parseDouble(JOptionPane.showInputDialog("Preço do Produto", produto.getPreco()));
            } catch (NumberFormatException e) {
                p = 0;
            }

            if (p <= 0) JOptionPane.showMessageDialog(null, "Valor inválido");


        } while (p <= 0);

        BigDecimal preco = BigDecimal.valueOf(p);
        produto.setPreco(preco);

        sucesso(produto);
        show(produto);
    }

    public static void sucesso(Produto produto) {
        JOptionPane.showMessageDialog(null, "Produto " + produto.getNome() + " atualizado com sucesso!");
    }
    public static void sucesso() {
        JOptionPane.showMessageDialog(null, "Produto salvo com sucesso!");
    }
    public static void show(Produto p){
        String produtoString = String.format("Produto: %s\nCategoria: %s\nDescrição: %s\nPreço: R$ %.2f\nData de Cadastro: %s",
                p.getNome(),
                p.getCategoria().getNome(),
                p.getDescricao(),
                p.getPreco(),
                p.getDataCadastro().toString());
        JOptionPane.showMessageDialog(null, produtoString);
    }
}