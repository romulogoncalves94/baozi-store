package com.baozi.store.record;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClienteRequest(
        @NotBlank(message = "O campo NOME não pode ser nulo ou vazio")
        @Size(min = 3, max = 300, message = "O campo NOME deve ter entre 3 e 300 caracteres.")
        String nome
) {}