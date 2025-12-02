package com.projeto.estoque.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.projeto.estoque.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> { }