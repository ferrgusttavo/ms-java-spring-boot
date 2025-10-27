package br.com.ferrgusttavo.ms_produtos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ProdutoRequestDto(
        Long id,
        @NotBlank String nome,
        @NotBlank @Positive Integer qtde,
        String descricao,
        @NotBlank @Positive Float preco
) { }
