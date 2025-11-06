package br.com.ferrgusttavo.ms_pedidos.services;

import br.com.ferrgusttavo.ms_pedidos.dto.PedidoRequestDto;
import br.com.ferrgusttavo.ms_pedidos.dto.PedidoResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PedidoService {
    Page<PedidoResponseDto> findAll(Pageable pageable);
    PedidoResponseDto findById(long id);
    PedidoResponseDto save(PedidoRequestDto pedidoRequestDto);
    void cancelPedido(long id);
    void confirmedPedido(long id);
}
