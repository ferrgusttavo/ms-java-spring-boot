package br.com.ferrgusttavo.ms_produtos.dto;

import br.com.ferrgusttavo.ms_produtos.model.Produto;

public record ProdutoResponseDto(
        Long id,
        String nome,
        Integer qtde,
        String descricao,
        Float preco
) {
    public ProdutoResponseDto(Produto produto) {
        this(
                produto.getId(),
                produto.getNome(),
                produto.getQtde(),
                produto.getDescricao(),
                produto.getPreco()
        );
    }
}
