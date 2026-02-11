package com.example.stock.entity;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ProduitRepository extends CrudRepository<Produit, Long> {
    Optional<Produit> findByNom(String nom);
}
