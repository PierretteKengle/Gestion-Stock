package com.example.stock.dto;

import java.time.LocalDateTime;
import java.util.List;

public class CommandeMessage {

    private long commandeId;
    private String clientEmail;
    private LocalDateTime dateCommande;
    private List<LigneCommandeDTO> lignes;

    public CommandeMessage() {}

    public CommandeMessage(Long commandeId, String clientEmail, LocalDateTime dateCommande, List<LigneCommandeDTO> lignes) {
        this.commandeId = commandeId;
        this.clientEmail = clientEmail;
        this.dateCommande = dateCommande;
        this.lignes = lignes;
    }

    public Long getCommandeId() { return commandeId; }
    public void setCommandeId(Long commandeId) { this.commandeId = commandeId; }

    public String getClientEmail() { return clientEmail; }
    public void setClientEmail(String clientEmail) { this.clientEmail = clientEmail; }

    public LocalDateTime getDateCommande() { return dateCommande; }
    public void setDateCommande(LocalDateTime dateCommande) { this.dateCommande = dateCommande; }

    public List<LigneCommandeDTO> getLignes() { return lignes; }
    public void setLignes(List<LigneCommandeDTO> lignes) { this.lignes = lignes; }

    public static class LigneCommandeDTO {
        private String libelle;
        private int quantite;
        private double prixUnitaire;

        public LigneCommandeDTO() {}

        public LigneCommandeDTO(String libelle, int quantite, double prixUnitaire) {
            this.libelle = libelle;
            this.quantite = quantite;
            this.prixUnitaire = prixUnitaire;
        }

        public String getLibelle() { return libelle; }
        public void setLibelle(String libelle) { this.libelle = libelle; }

        public int getQuantite() { return quantite; }
        public void setQuantite(int quantite) { this.quantite = quantite; }

        public double getPrixUnitaire() { return prixUnitaire; }
        public void setPrixUnitaire(double prixUnitaire) { this.prixUnitaire = prixUnitaire; }
    }
}
