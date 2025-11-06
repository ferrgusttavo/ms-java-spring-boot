package br.com.ferrgusttavo.ms_pedidos.model;

import br.com.ferrgusttavo.ms_pedidos.dto.PedidoRequestDto;
import br.com.ferrgusttavo.ms_pedidos.enums.StatusPedido;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataPedido;

    private List<Long> idProdutos;

    private BigDecimal valorTotal;

    @Enumerated(EnumType.STRING)
    private StatusPedido statusPedido;

    public static Pedido fromDto(PedidoRequestDto dto) {
        Pedido pedido = new Pedido();
        pedido.setId(dto.id());
        pedido.setIdProdutos(dto.idProdutos());
        return pedido;
    }
}
