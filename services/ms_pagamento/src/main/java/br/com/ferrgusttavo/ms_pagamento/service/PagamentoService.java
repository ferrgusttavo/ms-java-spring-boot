package br.com.ferrgusttavo.ms_pagamento.service;

import br.com.ferrgusttavo.ms_pagamento.dto.PagamentoRequestDto;

public interface PagamentoService {
    void processarPagamento(PagamentoRequestDto pagamentoRequestDto);
}
