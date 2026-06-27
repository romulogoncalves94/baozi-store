package com.baozi.store.service.impl;

import com.baozi.store.model.Pedido;
import com.baozi.store.record.PedidoRequest;
import com.baozi.store.record.PedidoResponse;
import com.baozi.store.repository.ClienteRepository;
import com.baozi.store.repository.PedidoRepository;
import com.baozi.store.repository.ProdutoRepository;
import com.baozi.store.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {
    
    private final PedidoRepository repository;

    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    @Override
    public void save(PedidoRequest request) {
        var cliente = clienteRepository.findById(request.clienteId())
                .orElseThrow(() -> new IllegalArgumentException("O Cliente do Id: " + request.clienteId() + " não foi encontrado!"));

        var produto = produtoRepository.findById(request.produtoId())
                .orElseThrow(() -> new IllegalArgumentException("O Produto do Id: " + request.produtoId() + " não foi encontrado!"));

        var pedido = Pedido.builder()
                .cliente(cliente)
                .produto(produto)
                .quantidade(request.quantidade())
                .build();

        repository.save(pedido);
    }

    @Override
    public PedidoResponse buscarPedidoPorId(Long id) {
        return repository.findById(id)
                .map(entity -> getResponse(entity))
                .orElseThrow(() -> new IllegalArgumentException("O Pedido do Id: " + id + " não foi encontrado!"));
    }

    @Override
    public List<PedidoResponse> buscarTodosPedidos() {
        return repository.findAll().stream()
                .map(entity -> getResponse(entity))
                .toList();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private PedidoResponse getResponse(Pedido pedido) {
        return PedidoResponse.builder()
                .id(pedido.getId())
                .clienteId(pedido.getCliente().getId())
                .produtoId(pedido.getProduto().getId())
                .quantidade(pedido.getQuantidade())
                .build();
    }

}
