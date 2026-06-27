package com.baozi.store.record;

import lombok.Builder;

@Builder
public record PedidoResponse(
        Long id,
        Long clienteId,
        Long produtoId,
        Integer quantidade
) {}