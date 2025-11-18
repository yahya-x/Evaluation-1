package org.ma.projet;

import org.ma.projet.classes.*;
import org.ma.projet.service.*;
import org.ma.projet.util.HibernateConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestProduitService {

    public static void main(String[] args) throws Exception {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        ProduitService produitService = context.getBean(ProduitService.class);
        CommandeService commandeService = context.getBean(CommandeService.class);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");


        Date debut = sdf.parse("01/03/2013");
        Date fin = sdf.parse("31/03/2013");
        List<produit> produitsEntreDates = produitService.findProduitsCommandesEntreDates(debut, fin);
        System.out.println("\nProduits commandés entre le 1 et le 31 mars 2013 :");
        for (produit p : produitsEntreDates) {
            System.out.println(p.getReference() + " - " + p.getPrix() + " DH");
        }


        commande commande = commandeService.findById(4L);
        List<produit> produitsCommande = produitService.findProduitsParCommande(commande);
        System.out.println("\nCommande : " + commande.getId() + "     Date : " + sdf.format(commande.getDate()));
        System.out.println("Liste des produits :");
        System.out.println("Référence\tPrix\tQuantité");

        for (produit p : produitsCommande) {
            System.out.println(p.getReference() + "\t" + p.getPrix() + " DH");
        }


        List<produit> produitsPrix = produitService.findProduitsPrixSuperieur100();
        System.out.println("\nProduits dont le prix est supérieur à 100 DH :");
        produitsPrix.forEach(p -> System.out.println(p.getReference() + " - " + p.getPrix() + " DH"));
    }
}