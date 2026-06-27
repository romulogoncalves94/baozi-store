package com.baozi.store.service;

import com.baozi.store.record.PedidoRequest;
import com.baozi.store.record.PedidoResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public interface PedidoService {
    void save(PedidoRequest request);
    PedidoResponse buscarPedidoPorId(Long id);
    List<PedidoResponse> buscarTodosPedidos();
    void delete(Long id);
}