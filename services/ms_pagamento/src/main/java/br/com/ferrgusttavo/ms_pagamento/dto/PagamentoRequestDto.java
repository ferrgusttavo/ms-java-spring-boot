package br.com.ferrgusttavo.ms_pagamento.dto;

import java.math.BigDecimal;

public record PagamentoRequestDto(
        Long pedidoId,
        BigDecimal valor
) {
}
