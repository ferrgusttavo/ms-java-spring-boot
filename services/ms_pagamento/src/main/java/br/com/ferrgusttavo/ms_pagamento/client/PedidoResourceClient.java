package br.com.ferrgusttavo.ms_pagamento.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(value = "mspedidos", path = "/pedidos")
public interface PedidoResourceClient {
    @PutMapping("/{id}/confirmed")
    ResponseEntity<?> confirmarPagamento(@PathVariable("id") Long id);
}
