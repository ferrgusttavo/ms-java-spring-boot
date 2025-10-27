package br.com.ferrgusttavo.ms_produtos.controller;

import br.com.ferrgusttavo.ms_produtos.dto.ProdutoRequestDto;
import br.com.ferrgusttavo.ms_produtos.dto.ProdutoResponseDto;
import br.com.ferrgusttavo.ms_produtos.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @GetMapping
    public ResponseEntity<Page<ProdutoResponseDto>> findAll(Pageable pageable) {
        Page<ProdutoResponseDto> produtos = produtoService.findAll(pageable);
        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDto> findById(@PathVariable("id") Long id) {
        ProdutoResponseDto produto = produtoService.findById(id);
        return ResponseEntity.ok(produto);
    }

    @PostMapping
    public ResponseEntity<ProdutoResponseDto> create(@RequestBody ProdutoRequestDto produtoRequestDto) {
        ProdutoResponseDto produto = produtoService.save(produtoRequestDto);
        return new ResponseEntity<>(produto, HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProdutoResponseDto> update(@PathVariable("id") Long id, @RequestBody ProdutoRequestDto produtoRequestDto) {
        ProdutoResponseDto produto = produtoService.update(id, produtoRequestDto);
        return ResponseEntity.ok(produto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProdutoResponseDto> delete(@PathVariable("id") Long id) {
        produtoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}