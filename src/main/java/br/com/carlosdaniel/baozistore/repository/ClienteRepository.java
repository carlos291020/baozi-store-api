package br.com.carlosdaniel.baozistore.repository;
import br.com.carlosdaniel.baozistore.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository extends JpaRepository<Cliente, Long> {}
