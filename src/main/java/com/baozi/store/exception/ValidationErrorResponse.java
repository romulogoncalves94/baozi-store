package com.baozi.store.exception;

public record ValidationErrorResponse(
        String campo,
        String mensagem
) {
}
