package dev.francisco.comercio.repository;

import dev.francisco.comercio.model.Categoria;
import dev.francisco.comercio.model.Produto;

import javax.swing.*;
import java.util.List;
import java.util.Vector;

public class ProdutoCollectionRepository {
    private static List<Produto> produtos;

    static{
        produtos = new Vector<>();

        Produto celular = new Produto();
        celular.setNome("Iphone 17 Pro Max")
                .setDescricao("Um smartphone de última geração")
                .setCategoria(CategoriaCollectionRepository.findByNome("Eletrônicos").get(0))
                .setPreco(java.math.BigDecimal.valueOf(1999.99))
                .setDataCadastro(java.time.LocalDateTime.now());

        save(celular);
    }

    public static Produto save(Produto produto) {
        if (!produtos.contains(produto)) {
            produto.setId((long) (produtos.size() + 1));
            produtos.add(produto);
            return produto;
        } else {
            JOptionPane.showMessageDialog(null, "Produto já existe!");
            return null;
        }
    }

    public static List<Produto> findAll() {
        return produtos;
    }

    public static Produto findById(Long id) {
        return produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static List<Produto> findByCategoria(Categoria categoria) {
        return produtos.stream()
                .filter(c -> c.getCategoria().equals(categoria))
                .toList();
    }
}
