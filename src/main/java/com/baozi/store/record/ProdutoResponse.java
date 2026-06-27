package com.baozi.store.record;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProdutoResponse(
        Long id,
        String nome,
        BigDecimal preco,
        Boolean estoque
) {}
