package com.baozi.store.controller;

import com.baozi.store.record.PedidoRequest;
import com.baozi.store.record.PedidoResponse;
import com.baozi.store.service.PedidoService;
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
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {
    
    private final PedidoService service;

    @PostMapping
    public ResponseEntity<Void> criarPedido(@Valid @RequestBody final PedidoRequest request) {
        service.save(request);
        return ResponseEntity.status(CREATED).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> buscarPedidoPorId(
            @NotNull(message = "O ID do Pedido precisa ser informado")
            @PathVariable final Long id) {
        return ResponseEntity.ok().body(service.buscarPedidoPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> buscarTodosPedidos() {
        return ResponseEntity.ok().body(service.buscarTodosPedidos());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPedido(
            @NotNull(message = "O ID do Pedido precisa ser informado")
            @PathVariable final Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
}
