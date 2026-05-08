package br.lda.eti.fastfurious.domain.repository;

import br.lda.eti.fastfurious.domain.model.CategoriaProduto;
import br.lda.eti.fastfurious.domain.model.Produto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author sesi3dia
 */
public interface ProdutoRepository extends JpaRepository<Produto, Long>{

    public List<Produto> findByCategoria(CategoriaProduto categoria);
    
}
