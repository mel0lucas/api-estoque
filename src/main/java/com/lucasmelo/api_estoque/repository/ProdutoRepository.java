package com.lucasmelo.api_estoque.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lucasmelo.api_estoque.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    boolean existsBySku(String sku);

    boolean existsBySkuAndIdNot(String sku, Long id);
}