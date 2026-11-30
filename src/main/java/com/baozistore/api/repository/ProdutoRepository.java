package com.baozistore.api.repository;

import com.baozistore.api.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório JPA para persistência dos produtos da Baozi Store.
 */
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
