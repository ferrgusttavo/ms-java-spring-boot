package br.com.ferrgusttavo.ms_pedidos.controller;

import br.com.ferrgusttavo.ms_pedidos.dto.PedidoRequestDto;
import br.com.ferrgusttavo.ms_pedidos.dto.PedidoResponseDto;
import br.com.ferrgusttavo.ms_pedidos.services.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @GetMapping
    public ResponseEntity<Page<PedidoResponseDto>>  findAll(Pageable pageable) {
        return ResponseEntity.ok(pedidoService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDto> findById(@PathVariable("id") long id) {
        return ResponseEntity.ok(pedidoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDto> create(@RequestBody PedidoRequestDto pedidoRequestDto) {
        PedidoResponseDto pedido = pedidoService.save(pedidoRequestDto);
        return new ResponseEntity<>(pedido, HttpStatus.CREATED);
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<?> delete(@PathVariable("id") long id) {
        pedidoService.cancelPedido(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/confirmed")
    public ResponseEntity<?> confirmarPedido(@PathVariable("id") long id) {
        pedidoService.confirmedPedido(id);
        return ResponseEntity.ok().build();
    }
}
