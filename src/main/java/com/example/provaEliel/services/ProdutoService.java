package com.example.provaEliel.services;

import com.example.provaEliel.models.ProdutoModel;
import com.example.provaEliel.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoModel criarProduto(ProdutoModel produtoModel) {
        return produtoRepository.save(produtoModel);
    }

    public List<ProdutoModel> listarTodosProdutos() {
        return produtoRepository.findAll();
    }

    public ProdutoModel findById(Long id) {
        if (produtoRepository.existsById(id)) {
            return produtoRepository.findById(id).get();
        }
        return null;
    }

    public ProdutoModel atualizarProduto(ProdutoModel produtoModel, Long id) {
        ProdutoModel novoProduto = findById(id);
        if (novoProduto == null) {
            return null;
        }
        novoProduto.setNome(produtoModel.getNome());
        novoProduto.setPreco(produtoModel.getPreco());
        novoProduto.setDescricao(produtoModel.getDescricao());
        return produtoRepository.save(novoProduto);
    }

    public boolean deletarProduto(Long id) {
        if(produtoRepository.existsById(id)) {
            produtoRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
