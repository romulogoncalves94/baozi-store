package com.baozi.store.service;

import com.baozi.store.record.ClienteRequest;
import com.baozi.store.record.ClienteResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public interface ClienteService {
    void save(ClienteRequest request);
    ClienteResponse buscarClientePorId(Long id);
    List<ClienteResponse> buscarTodosClientes();
    void delete(Long id);
}
