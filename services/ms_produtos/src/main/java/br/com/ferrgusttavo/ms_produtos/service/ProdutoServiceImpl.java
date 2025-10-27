package br.com.ferrgusttavo.ms_produtos.service;

import br.com.ferrgusttavo.ms_produtos.dto.ProdutoRequestDto;
import br.com.ferrgusttavo.ms_produtos.dto.ProdutoResponseDto;
import br.com.ferrgusttavo.ms_produtos.model.Produto;
import br.com.ferrgusttavo.ms_produtos.repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository produtoRepository;

    @Override
    public Page<ProdutoResponseDto> findAll(Pageable pageable) {
        return produtoRepository
                .findAll(pageable)
                .map(ProdutoResponseDto::new);
    }

    @Override
    public ProdutoResponseDto findById(Long id) {
        return produtoRepository
                .findById(id)
                .map(ProdutoResponseDto::new)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado."));
    }

    @Override
    public ProdutoResponseDto save(ProdutoRequestDto produtoRequestDto) {
        Produto produto = Produto.fromDto(produtoRequestDto);
        return new ProdutoResponseDto(produtoRepository.save(produto));
    }

    @Override
    public ProdutoResponseDto update(Long id, ProdutoRequestDto produtoRequestDto) {
        Produto produto = produtoRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado."));

        Optional.ofNullable(produtoRequestDto.nome()).ifPresent(produto::setNome);
        Optional.ofNullable(produtoRequestDto.preco()).ifPresent(produto::setPreco);
        Optional.ofNullable(produtoRequestDto.qtde()).ifPresent(produto::setQtde);
        Optional.ofNullable(produtoRequestDto.descricao()).ifPresent(produto::setDescricao);

        return new ProdutoResponseDto(produtoRepository.save(produto));
    }

    @Override
    public void deleteById(Long id) {
        var produto = produtoRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado."));

        produtoRepository.delete(produto);
    }
}
