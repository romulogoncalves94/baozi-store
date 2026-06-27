package com.baozi.store.record;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record ClienteResponse(
        Long id,
        String nome,
        LocalDate clienteDesde
) {}