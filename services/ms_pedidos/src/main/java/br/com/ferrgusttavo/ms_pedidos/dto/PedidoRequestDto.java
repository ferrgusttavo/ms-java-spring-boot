package br.com.ferrgusttavo.ms_pedidos.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record PedidoRequestDto(
        Long id,
        @NotBlank List<Long> idProdutos
) { }
