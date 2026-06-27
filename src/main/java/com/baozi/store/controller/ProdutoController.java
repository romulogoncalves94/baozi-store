package com.baozi.store.controller;

import com.baozi.store.record.ProdutoRequest;
import com.baozi.store.record.ProdutoResponse;
import com.baozi.store.service.ProdutoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService service;

    @PostMapping
    public ResponseEntity<Void> criarProduto(@Valid @RequestBody final ProdutoRequest request) {
        service.save(request);
        return ResponseEntity.status(CREATED).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponse> buscarProdutoPorId(
            @NotNull(message = "O ID do Produto precisa ser informado")
            @PathVariable final Long id) {
        return ResponseEntity.ok().body(service.buscarProdutoPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoResponse>> buscarTodosProdutos() {
        return ResponseEntity.ok().body(service.buscarTodosProdutos());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(
            @NotNull(message = "O ID do Produto precisa ser informado")
            @PathVariable final Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
}
