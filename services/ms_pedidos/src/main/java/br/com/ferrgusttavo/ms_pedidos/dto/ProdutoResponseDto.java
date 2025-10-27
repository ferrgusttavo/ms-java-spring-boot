package br.com.ferrgusttavo.ms_pedidos.dto;

public record ProdutoResponseDto(
        Long id,
        String nome,
        Integer qtde,
        String descricao,
        Float preco
) {
}
