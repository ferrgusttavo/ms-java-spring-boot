package br.com.ferrgusttavo.ms_pagamento.repository;

import br.com.ferrgusttavo.ms_pagamento.model.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
}
