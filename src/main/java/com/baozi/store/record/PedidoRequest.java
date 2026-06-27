package com.baozi.store.record;

import jakarta.validation.constraints.NotNull;

public record PedidoRequest(
        @NotNull(message = "O campo CLIENTE não pode ser nulo ou vazio")
        Long clienteId,

        @NotNull(message = "O campo PRODUTO não pode ser nulo ou vazio")
        Long produtoId,

        @NotNull(message = "O campo QUANTIDADE do Produto não pode ser nulo ou vazio")
        Integer quantidade
) {}