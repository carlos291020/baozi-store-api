package br.com.carlosdaniel.baozistore.repository;
import br.com.carlosdaniel.baozistore.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProdutoRepository extends JpaRepository<Produto, Long> {}
