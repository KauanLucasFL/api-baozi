package com.baozistore.api.repository;

import com.baozistore.api.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório JPA para persistência dos pedidos realizados na Baozi Store.
 */
@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

	boolean existsByClienteId(Long clienteId);

	boolean existsByProdutoId(Long produtoId);
}
