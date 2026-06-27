package com.baozi.store.service.impl;

import com.baozi.store.model.Cliente;
import com.baozi.store.record.ClienteRequest;
import com.baozi.store.record.ClienteResponse;
import com.baozi.store.repository.ClienteRepository;
import com.baozi.store.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.time.LocalDate.now;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repository;

    @Override
    public void save(ClienteRequest request) {
        var cliente = getEntity(request);
        repository.save(cliente);
    }

    @Override
    public ClienteResponse buscarClientePorId(Long id) {
        return repository.findById(id)
                .map(entity -> getResponse(entity))
                .orElseThrow(() -> new IllegalArgumentException("O Cliente do Id: " + id + " não foi encontrado!"));
    }

    @Override
    public List<ClienteResponse> buscarTodosClientes() {
        return repository.findAll().stream()
                .map(entity -> getResponse(entity))
                .toList();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private Cliente getEntity(ClienteRequest request) {
        return Cliente.builder()
                .nome(request.nome())
                .clienteDesde(now())
                .build();
    }

    private ClienteResponse getResponse(Cliente cliente) {
        return ClienteResponse.builder()
                .id(cliente.getId())
                .nome(cliente.getNome())
                .clienteDesde(cliente.getClienteDesde())
                .build();
    }

}
