package org.ma.projet.classes;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQuery;
import java.util.List;

import org.ma.projet.classes.*;

@NamedQuery(
        name = "Produit.findPrixSuperieurA100",
        query = "FROM produit p WHERE p.prix > 100"
)
@Entity
public class produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;

    private double prix;

    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private categorie categorie;

    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL)
    private List<lignecommandeproduit> ligneCommandes;

    public produit() {
    }

    public produit( String reference, double prix, categorie categorie, List<lignecommandeproduit> ligneCommandes) {
        this.reference = reference;
        this.prix = prix;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(categorie categorie) {
        this.categorie = categorie;
    }

    public List<lignecommandeproduit> getLigneCommandes() {
        return ligneCommandes;
    }

    public void setLigneCommandes(List<lignecommandeproduit> ligneCommandes) {
        this.ligneCommandes = ligneCommandes;
    }
}
