package com.baozi.store.service.impl;

import com.baozi.store.model.Produto;
import com.baozi.store.record.ProdutoRequest;
import com.baozi.store.record.ProdutoResponse;
import com.baozi.store.repository.ProdutoRepository;
import com.baozi.store.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoServiceImpl implements ProdutoService {
    
    private final ProdutoRepository repository;

    @Override
    public void save(ProdutoRequest request) {
        var produto = getEntity(request);
        repository.save(produto);
    }

    @Override
    public ProdutoResponse buscarProdutoPorId(Long id) {
        return repository.findById(id)
                .map(entity -> getResponse(entity))
                .orElseThrow(() -> new IllegalArgumentException("O Produto do Id: " + id + " não foi encontrado!"));
    }

    @Override
    public List<ProdutoResponse> buscarTodosProdutos() {
        return repository.findAll().stream()
                .map(entity -> getResponse(entity))
                .toList();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private Produto getEntity(ProdutoRequest request) {
        return Produto.builder()
                .nome(request.nome())
                .preco(request.preco())
                .estoque(request.estoque())
                .build();
    }

    private ProdutoResponse getResponse(Produto produto) {
        return ProdutoResponse.builder()
                .id(produto.getId())
                .nome(produto.getNome())
                .preco(produto.getPreco())
                .estoque(produto.getEstoque())
                .build();
    }

}
