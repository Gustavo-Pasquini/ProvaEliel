package com.example.provaEliel.controllers;

import com.example.provaEliel.models.ProdutoModel;
import com.example.provaEliel.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(path = "/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<ProdutoModel> criarProduto(@RequestBody ProdutoModel produtoModel) {
        ProdutoModel request = produtoService.criarProduto(produtoModel);
        URI uri =  ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(request.getId()).toUri();
        return ResponseEntity.created(uri).body(request);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoModel>> listarTodosProdutos() {
        List<ProdutoModel> request = produtoService.listarTodosProdutos();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<ProdutoModel> findById(@PathVariable Long id) {
        ProdutoModel request = produtoService.findById(id);
        if (request == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(request);
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<ProdutoModel> atualizarProduto(@RequestBody ProdutoModel produtoModel, @PathVariable Long id) {
        ProdutoModel request = produtoService.atualizarProduto(produtoModel, id);
        if (request == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(request);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        boolean isDeleted = produtoService.deletarProduto(id);
        if (isDeleted) {
            return ResponseEntity.noContent().build();

        }
        return ResponseEntity.notFound().build();
    }
}
