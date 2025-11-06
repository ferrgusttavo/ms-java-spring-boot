package br.com.ferrgusttavo.ms_pagamento.service;

import br.com.ferrgusttavo.ms_pagamento.client.PedidoResourceClient;
import br.com.ferrgusttavo.ms_pagamento.dto.PagamentoRequestDto;
import br.com.ferrgusttavo.ms_pagamento.enums.StatusPagamento;
import br.com.ferrgusttavo.ms_pagamento.model.Pagamento;
import br.com.ferrgusttavo.ms_pagamento.repository.PagamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PagamentoServiceImpl implements PagamentoService {

    private final PagamentoRepository pagamentoRepository;
    private final PedidoResourceClient pedidoClient;

    @Override
    public void processarPagamento(PagamentoRequestDto pagamentoRequestDto) {
        String codigoPagamento = UUID.randomUUID().toString();

        LocalDateTime dataAtual = LocalDateTime.now();

        LocalDateTime dataExpiracao = dataAtual.plusHours(24);

        Pagamento pagamento = Pagamento.fromDto(pagamentoRequestDto);
        pagamento.setCodigo(codigoPagamento);
        pagamento.setExpiracao(dataExpiracao);
        pagamento.setStatusPagamento(StatusPagamento.CONFIRMADO);

        pagamentoRepository.save(pagamento);

        pedidoClient.confirmarPagamento(pagamento.getPedidoId());
    }
}
