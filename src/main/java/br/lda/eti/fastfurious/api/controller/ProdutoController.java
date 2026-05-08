package br.lda.eti.fastfurious.api.controller;

import br.lda.eti.fastfurious.domain.dto.ProdutoDTO;
import br.lda.eti.fastfurious.domain.model.CategoriaProduto;
import br.lda.eti.fastfurious.domain.model.Produto;
import br.lda.eti.fastfurious.domain.repository.ProdutoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @author sesi3dia
 */
@RestController
@RequestMapping("/fastfurious")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping("/produto")
     @Parameter(name = "produto", description = "produto  ", example = "1")
    @Operation(summary = "Get a produto by id", description = "Returns a produto as per the id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "404", description = "Not found - The produto was not found")
    })
    public List<Produto> listas() {
        return produtoRepository.findAll();
    }

    @GetMapping("/produto/{produtoID}")
     @Parameter(name = "id", description = "cliente id", example = "1")
    @Operation(summary = "Get a produto by id", description = "Returns a produto as per the id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "404", description = "Not found - The produto was not found")
    })
    public ResponseEntity<Produto> buscar(@PathVariable Long produtoID) {
        Optional<Produto> produto = produtoRepository.findById(produtoID);
        if (produto.isPresent()) {
            return ResponseEntity.ok(produto.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/produto")
     @Parameter(name = "produto", description = "add produto ")
    @Operation(summary = "Adicionar produto", description = "Returns a produto as per the id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "400", description = "Bad Request")
    })
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoDTO adicionar(@Valid@RequestBody ProdutoDTO produtoDTO) {
   
        Produto produtoParaGuardar = new Produto(produtoDTO);
        
     
        Produto produtoSalvo = produtoRepository.save(produtoParaGuardar);
        

        return new ProdutoDTO(
            produtoSalvo.getId(),
            produtoSalvo.getNome(),
            produtoSalvo.getPreco(),
            produtoSalvo.getDescricao(),
            produtoSalvo.getCategoria()
        );
    }
    @PutMapping("/produto/{produtoID}")
     @Parameter(name = "produto id", description = "atualizar produto", example = "1")
    @Operation(summary = "Atualizar cliente", description = "Returns a produto as per the id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "404", description = "Not found - The produto was not found")
    })
public ResponseEntity<Produto> atualizar(@Valid@PathVariable Long produtoID,
                                         @RequestBody Produto produto) {


    if (!produtoRepository.existsById(produtoID)) {
        return ResponseEntity.notFound().build();
    }

    produto.setId(produtoID);
    
    produto = produtoRepository.save(produto);
    return ResponseEntity.ok(produto);
}
@DeleteMapping("/produto/{produtoID}")
  @Parameter(name = " excluir id", description = "excluir produto", example = "1")
    @Operation(summary = "Excluir produto", description = "Returns a produto as per the id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "404", description = "Not found - The pedido was not found")
    }) 
public ResponseEntity<Void> excluir(@PathVariable Long produtoID) {
    

    if (!produtoRepository.existsById(produtoID)) {
        return ResponseEntity.notFound().build();
    }

    produtoRepository.deleteById(produtoID);
    return ResponseEntity.noContent().build();
}
@GetMapping("/produto/cat/{categoria}")
@Parameter(name = "produto categoria", description = "produto categoria ", example = "1")
    @Operation(summary = "Get a produto by categoria", description = "Returns a produto as per the categoria")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "404", description = "Not found - The produto was not found")
    })
    public List<Produto> listarPorCategoria(@PathVariable CategoriaProduto categoria) {
        return produtoRepository.findByCategoria(categoria);
    }
}

