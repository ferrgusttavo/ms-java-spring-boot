package br.com.ferrgusttavo.ms_pedidos.services;

import br.com.ferrgusttavo.ms_pedidos.clients.ProdutoResourceClient;
import br.com.ferrgusttavo.ms_pedidos.dto.PedidoRequestDto;
import br.com.ferrgusttavo.ms_pedidos.dto.PedidoResponseDto;
import br.com.ferrgusttavo.ms_pedidos.dto.ProdutoResponseDto;
import br.com.ferrgusttavo.ms_pedidos.enums.StatusPedido;
import br.com.ferrgusttavo.ms_pedidos.model.Pedido;
import br.com.ferrgusttavo.ms_pedidos.repository.PedidoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.ws.rs.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProdutoResourceClient clientProduto;

    @Override
    public Page<PedidoResponseDto> findAll(Pageable pageable) {
        return pedidoRepository.findAll(pageable).map(PedidoResponseDto::new);
    }

    @Override
    public PedidoResponseDto findById(long id) {
        return pedidoRepository.findById(id).map(PedidoResponseDto::new)
                .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado."));
    }

    @Override
    public PedidoResponseDto save(PedidoRequestDto pedidoRequestDto) {
        List<ResponseEntity<ProdutoResponseDto>> produtosDoPedido;

        try {
            produtosDoPedido = pedidoRequestDto.idProdutos().stream()
                    .map(clientProduto::findById)
                    .toList();

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Um ou mais IDs de produto não existem.", ex);

        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Erro ao validar produtos.", ex);
        }

        if (produtosDoPedido.size() != pedidoRequestDto.idProdutos().size()) {
            throw new BadRequestException("Produtos inválidos");
        }

        Pedido pedido = Pedido.fromDto(pedidoRequestDto);
        pedido.setDataPedido(LocalDateTime.now());
        pedido.setStatusPedido(StatusPedido.CRIADO);

        return new PedidoResponseDto(pedidoRepository.save(pedido));
    }

    @Override
    public void cancelPedido(long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado."));

        pedido.setStatusPedido(StatusPedido.CANCELADO);
        pedidoRepository.save(pedido);
    }
}
