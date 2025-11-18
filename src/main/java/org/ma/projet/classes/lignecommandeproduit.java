package org.ma.projet.classes;

import jakarta.persistence.*;

@Entity
public class lignecommandeproduit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String quantite;

    @ManyToOne
    @JoinColumn(name = "commande_id")
        private commande commande;

    @ManyToOne
    @JoinColumn(name = "produit_id")
    private produit produit;

    public lignecommandeproduit() {
    }

    public lignecommandeproduit(String quantite) {
        this.quantite = quantite;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getQuantite() {
        return quantite;
    }

    public void setQuantite(String quantite) {
        this.quantite = quantite;
    }

    public commande getCommande() {
        return commande;
    }

    public void setCommande(commande commande) {
        this.commande = commande;
    }

    public produit getProduit() {
        return produit;
    }

    public void setProduit(produit produit) {
        this.produit = produit;
    }
}
