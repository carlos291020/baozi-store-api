package br.com.carlosdaniel.baozistore.repository;
import br.com.carlosdaniel.baozistore.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PedidoRepository extends JpaRepository<Pedido, Long> {}
