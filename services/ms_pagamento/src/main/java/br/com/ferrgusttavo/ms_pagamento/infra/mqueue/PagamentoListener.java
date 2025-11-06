package br.com.ferrgusttavo.ms_pagamento.infra.mqueue;

import br.com.ferrgusttavo.ms_pagamento.config.RabbitMQConsumerConfig;
import br.com.ferrgusttavo.ms_pagamento.dto.PagamentoRequestDto;
import br.com.ferrgusttavo.ms_pagamento.service.PagamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PagamentoListener {

    private final PagamentoService pagamentoService;

    @RabbitListener(queues = RabbitMQConsumerConfig.QUEUE_NAME)
    public void processarPagamento(PagamentoRequestDto pagamentoDto) {

        System.out.println("Recebido pedido de pagamento: " + pagamentoDto.pedidoId());
        System.out.println("Valor: " + pagamentoDto.valor());

        pagamentoService.processarPagamento(pagamentoDto);

        System.out.println("Pagamento para o pedido " + pagamentoDto.pedidoId() + " processado com sucesso!");
    }
}
