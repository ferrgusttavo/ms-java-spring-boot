package br.com.ferrgusttavo.ms_produtos.service;

import br.com.ferrgusttavo.ms_produtos.dto.ProdutoRequestDto;
import br.com.ferrgusttavo.ms_produtos.dto.ProdutoResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProdutoService {
    Page<ProdutoResponseDto> findAll(Pageable pageable);
    ProdutoResponseDto findById(Long id);
    ProdutoResponseDto save(ProdutoRequestDto produtoRequestDto);
    ProdutoResponseDto update(Long id, ProdutoRequestDto produtoRequestDto);
    void deleteById(Long id);
}
