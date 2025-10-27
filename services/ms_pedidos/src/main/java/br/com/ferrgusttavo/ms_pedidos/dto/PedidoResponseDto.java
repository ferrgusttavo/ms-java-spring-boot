package br.com.ferrgusttavo.ms_pedidos.dto;

import br.com.ferrgusttavo.ms_pedidos.enums.StatusPedido;
import br.com.ferrgusttavo.ms_pedidos.model.Pedido;

import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponseDto(
        Long id,
        LocalDateTime dataPedido,
        List<Long> idProdutos,
        StatusPedido statusPedido
) {
    public PedidoResponseDto(Pedido pedido) {
        this(
                pedido.getId(),
                pedido.getDataPedido(),
                pedido.getIdProdutos(),
                pedido.getStatusPedido()
        );
    }
}
