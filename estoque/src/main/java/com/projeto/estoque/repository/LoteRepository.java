package com.projeto.estoque.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projeto.estoque.model.Lote;

public interface LoteRepository extends JpaRepository<Lote, Long> {
    List<Lote> findByProdutoIdOrderByValidadeAsc(Long produtoId);
}