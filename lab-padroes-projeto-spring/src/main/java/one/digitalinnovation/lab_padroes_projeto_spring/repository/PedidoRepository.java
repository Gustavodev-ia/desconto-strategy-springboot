package one.digitalinnovation.lab_padroes_projeto_spring.repository;

import one.digitalinnovation.lab_padroes_projeto_spring.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido,Long> {
}
