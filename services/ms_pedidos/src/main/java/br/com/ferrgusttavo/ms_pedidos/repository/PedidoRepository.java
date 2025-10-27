package br.com.ferrgusttavo.ms_pedidos.repository;

import br.com.ferrgusttavo.ms_pedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> { }
