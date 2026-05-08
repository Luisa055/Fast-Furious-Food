/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.lda.eti.fastfurious.api.controller;

import br.lda.eti.fastfurious.domain.dto.AtualizaStatusDTO;
import br.lda.eti.fastfurious.domain.dto.PedidoDTO;
import br.lda.eti.fastfurious.domain.model.Pedido;
import br.lda.eti.fastfurious.domain.model.StatusPedido;
import br.lda.eti.fastfurious.domain.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fastfurious/pedido")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

   
    @GetMapping
    @Operation(summary = "Get a pedido by id", description = "Returns a pedido as per the id")
    @ApiResponses(value = {
   @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
    @ApiResponse(responseCode = "404", description = "Not found - The pedido was not found")
    })

    public List<Pedido> listar() {
        return pedidoService.listarTodos();
    }

  
    @GetMapping("/{id}")
    @Parameter(name = "id", description = "pedido id", example = "1")
    @Operation(summary = "Get a pedido by id", description = "Returns a pedido as per the id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "404", description = "Not found - The pedido was not found")
    })
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

   
    @PostMapping
     @Parameter(name = "pedido", description = "add pedido ")
    @Operation(summary = "Adicionar pedido", description = "Returns a pedido as per the id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "400", description = "Bad Request")
    })
    public ResponseEntity<Pedido> criar(@RequestBody PedidoDTO pedido) {
        return ResponseEntity.status(HttpStatus.CREATED).body( pedidoService.salvar(pedido) );
    }

   
    @PutMapping("/{id}")
    @Parameter(name = "pedido id", description = "atualizar pedido", example = "1")
    @Operation(summary = "Atualizar pedido", description = "Returns a pedido as per the id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "404", description = "Not found - The pedido was not found")
    })
    public ResponseEntity<Pedido> alterar(@PathVariable Long id, @RequestBody Pedido pedido) {
        return ResponseEntity.ok(pedidoService.alterar(id, pedido));
    }

   
    @DeleteMapping("/{id}")
     @Parameter(name = " excluir id", description = "excluir pedido", example = "1")
    @Operation(summary = "Excluir pedido", description = "Returns a pedido as per the id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "404", description = "Not found - The pedido was not found")
    }) 
    public ResponseEntity<Void> cancelar(@PathVariable Long id) {
        pedidoService.cancelarPedido(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/status/{status}")
     @Parameter(name = "status", description = "pedido status", example = "1")
    @Operation(summary = "Get a pedido by status", description = "Returns a pedido as per the status")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "404", description = "Not found - The pedido was not found")
    })
    public List<Pedido> listarPorStatus(@PathVariable StatusPedido status) {
        return pedidoService.listarPorStatus(status);
    }

   
    @PutMapping("/status/{id}")
     @Parameter(name = "pedido id status", description = "atualizar pedido id status", example = "1")
    @Operation(summary = "Atualizar pedido id status", description = "Returns a pedido as per the id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "404", description = "Not found - The pedido was not found")
    })
    public ResponseEntity<Pedido> mudarStatus(@PathVariable Long id, @RequestBody AtualizaStatusDTO esqueletoStatus) {
        return ResponseEntity.ok(pedidoService.atualizarStatus(id, esqueletoStatus.status()));
    }
}