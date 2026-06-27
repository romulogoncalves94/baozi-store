package com.baozi.store.service;

import com.baozi.store.record.ProdutoRequest;
import com.baozi.store.record.ProdutoResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public interface ProdutoService {
    void save(@Valid ProdutoRequest request);
    ProdutoResponse buscarProdutoPorId(Long id);
    List<ProdutoResponse> buscarTodosProdutos();
    void delete(Long id);
}
