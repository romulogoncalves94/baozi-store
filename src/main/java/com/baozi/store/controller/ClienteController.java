package com.baozi.store.controller;

import com.baozi.store.record.ClienteRequest;
import com.baozi.store.record.ClienteResponse;
import com.baozi.store.service.ClienteService;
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
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService service;

    @PostMapping
    public ResponseEntity<Void> criarCliente(@Valid @RequestBody final ClienteRequest request) {
        service.save(request);
        return ResponseEntity.status(CREATED).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> buscarClientePorId(
            @NotNull(message = "O ID do Cliente precisa ser informado")
            @PathVariable final Long id) {
        return ResponseEntity.ok().body(service.buscarClientePorId(id));
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponse>> buscarTodosClientes() {
        return ResponseEntity.ok().body(service.buscarTodosClientes());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCliente(
            @NotNull(message = "O ID do Cliente precisa ser informado")
            @PathVariable final Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
