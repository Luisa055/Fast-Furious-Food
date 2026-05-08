/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 */
package br.lda.eti.fastfurious.domain.service;

import br.lda.eti.fastfurious.domain.dto.ItemPedidoDTO;
import br.lda.eti.fastfurious.domain.dto.PedidoDTO;
import br.lda.eti.fastfurious.domain.model.ItemPedido;
import br.lda.eti.fastfurious.domain.model.Pedido;
import br.lda.eti.fastfurious.domain.model.Produto;
import br.lda.eti.fastfurious.domain.model.StatusPedido;
import br.lda.eti.fastfurious.domain.repository.PedidoRepository;
import br.lda.eti.fastfurious.domain.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

   
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    
    public List<Pedido> listarPorStatus(StatusPedido status) {
        return pedidoRepository.findByStatus(status);
    }

    
    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado com o ID: " + id));
    }

    
    @Transactional
    public Pedido salvar(PedidoDTO dto) {
        Pedido pedido = new Pedido();
        pedido.setCliente(dto.cliente());
        pedido.setCpf(dto.cpf());
        pedido.setStatus(StatusPedido.ABERTO); 
        pedido.setDtAbertura(LocalDateTime.now());

        if (dto.itens() != null && !dto.itens().isEmpty()) {
            for (ItemPedidoDTO itemDto : dto.itens()) {
                
                Produto produto = produtoRepository.findById(itemDto.produtoId())
                        .orElseThrow(() -> new RuntimeException("Produto ID " + itemDto.produtoId() + " não existe."));

                ItemPedido item = new ItemPedido();
                item.setPedido(pedido);
                item.setProduto(produto);
                item.setQtd(itemDto.quantidade()); 
                item.setVlrUnit(Double.parseDouble(produto.getPreco())); 
                item.setObs(itemDto.observacao());
                item.setDesconto(itemDto.desconto() != null ? itemDto.desconto() : 0.0);

                pedido.getItens().add(item);
            }
        } else {
            throw new RuntimeException("Um pedido deve conter pelo menos um item.");
        }

        return pedidoRepository.save(pedido);
    }


    @Transactional
    public Pedido atualizarStatus(Long id, StatusPedido novoStatus) {
        Pedido pedido = buscarPorId(id);
        pedido.setStatus(novoStatus);

        if (novoStatus == StatusPedido.PRONTO) {
            pedido.setDtFechamento(LocalDateTime.now()); 
        } else if (novoStatus == StatusPedido.ENTREGUE) {
            pedido.setDtEntrega(LocalDateTime.now()); 
        }
        return pedidoRepository.save(pedido);
    }

   
    @Transactional
    public Pedido alterar(Long id, Pedido dadosAtualizados) {
        Pedido pedidoExistente = buscarPorId(id);
        pedidoExistente.setCliente(dadosAtualizados.getCliente());
        pedidoExistente.setCpf(dadosAtualizados.getCpf());
        return pedidoRepository.save(pedidoExistente);
    }

  
    @Transactional
    public void cancelarPedido(Long id) {
        Pedido pedido = buscarPorId(id);
        pedido.setStatus(StatusPedido.CANCELADO);
        pedidoRepository.save(pedido);
    }
}