package com.baozi.store.record;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProdutoRequest(
        @NotBlank(message = "O campo NOME não pode ser nulo ou vazio")
        @Size(min = 3, max = 30, message = "O campo NOME deve ter entre 3 e 300 caracteres.")
        String nome,

        @NotNull(message = "O campo PREÇO não pode ser nulo ou vazio")
        BigDecimal preco,

        @NotNull(message = "O campo ESTOQUE não pode ser nulo ou vazio")
        Boolean estoque
) {}
