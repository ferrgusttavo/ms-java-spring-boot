package br.com.ferrgusttavo.ms_pagamento.model;

import br.com.ferrgusttavo.ms_pagamento.dto.PagamentoRequestDto;
import br.com.ferrgusttavo.ms_pagamento.enums.StatusPagamento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_pagamentos")
public class Pagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal valor;

    private String codigo;

    private LocalDateTime expiracao;

    private Long pedidoId;

    @Enumerated(EnumType.STRING)
    private StatusPagamento statusPagamento;

    public static Pagamento fromDto(PagamentoRequestDto requestDto) {
        var pagamento = new Pagamento();
        pagamento.setPedidoId(requestDto.pedidoId());
        pagamento.setValor(requestDto.valor());
        return pagamento;
    }
}
