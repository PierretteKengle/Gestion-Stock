package com.example.stock.service;

import com.example.stock.dto.CommandeMessage;
import com.example.stock.entity.Produit;
import com.example.stock.entity.ProduitRepository;
import org.springframework.stereotype.Service;


@Service
public class StockService {

    private final ProduitRepository produitRepository;

    public StockService(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    public void traiterCommande(CommandeMessage commande){
        System.out.println("traitement de la commande" + commande.getCommandeId());

        for (var ligne : commande.getLignes()) {
            var produitOpt = produitRepository.findByNom(ligne.getLibelle());

            if (produitOpt.isPresent()) {
                Produit produit = produitOpt.get();

                if (produit.getQuantiteStock() >= ligne.getQuantite()) {
                    // Stock suffisant : décrémenter
                    produit.setQuantiteStock(produit.getQuantiteStock() - ligne.getQuantite());
                    produitRepository.save(produit);
                    System.out.println("✅ Stock mis à jour pour " + produit.getNom() +
                            " (reste: " + produit.getQuantiteStock() + ")");
                } else {
                    // Stock insuffisant
                    System.out.println("⚠️ Stock insuffisant pour " + produit.getNom() +
                            " (demandé: " + ligne.getQuantite() +
                            ", disponible: " + produit.getQuantiteStock() + ")");
                }
            } else {
                System.out.println("❌ Produit non trouvé : " + ligne.getLibelle());
            }
        }
    }

    public Iterable<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    public void ajouterProduit(String nom, int quantite, double prix) {
        Produit produit = new Produit(nom, quantite, prix);
        produitRepository.save(produit);
    }
}
