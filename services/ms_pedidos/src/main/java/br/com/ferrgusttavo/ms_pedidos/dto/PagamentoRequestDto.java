package br.com.ferrgusttavo.ms_pedidos.dto;

import java.math.BigDecimal;

public record PagamentoRequestDto(
        Long pedidoId,
        BigDecimal valor
) {
}
