package br.com.ferrgusttavo.ms_pedidos.clients;

import br.com.ferrgusttavo.ms_pedidos.dto.ProdutoResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "msprodutos", path = "/produtos")
public interface ProdutoResourceClient {
    @GetMapping("/{id}")
    ResponseEntity<ProdutoResponseDto> findById(@PathVariable("id") Long id);
}
