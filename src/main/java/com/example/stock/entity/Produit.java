package com.example.stock.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Produit {
    @Id
    @GeneratedValue
    private long id;

    private String nom;
    private int quantiteStock;
    private double prixUnitaire;

    public Produit() {
    }

    public Produit(String nom, int quantiteStock, double prixUnitaire) {
        this.nom = nom;
        this.quantiteStock = quantiteStock;
        this.prixUnitaire = prixUnitaire;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getQuantiteStock() {
        return quantiteStock;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setQuantiteStock(int quantiteStock) {
        this.quantiteStock = quantiteStock;
    }

    public void setPrixUnitaire(double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }
}
