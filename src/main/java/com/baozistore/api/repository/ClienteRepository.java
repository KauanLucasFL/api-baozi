package com.baozistore.api.repository;

import com.baozistore.api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório JPA para persistência dos clientes da Baozi Store.
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
