package org.ma.projet.classes;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
public class commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Temporal(TemporalType.DATE)
    private Date date;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL)
    private List<lignecommandeproduit> lignecommandeproduits;

    public commande() {
    }

    public commande( Date date) {
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public List<lignecommandeproduit> getLignecommandeproduits() {
        return lignecommandeproduits;
    }

    public void setLignecommandeproduits(List<lignecommandeproduit> lignecommandeproduits) {
        this.lignecommandeproduits = lignecommandeproduits;
    }
}
