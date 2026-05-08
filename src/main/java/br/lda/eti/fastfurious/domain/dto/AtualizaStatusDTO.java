package br.lda.eti.fastfurious.domain.dto;

import br.lda.eti.fastfurious.domain.model.StatusPedido;
import jakarta.validation.constraints.NotNull;

/**
 *
 * @author sesi3dia
 */
public record AtualizaStatusDTO(
        
        @NotNull(message = "Status OBRIGATORIO!")
        StatusPedido status
        
        ) {

}
