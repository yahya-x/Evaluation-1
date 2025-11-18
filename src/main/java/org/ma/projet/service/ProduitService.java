package org.ma.projet.service;

import org.ma.projet.dao.IDao;
import org.ma.projet.classes.*;
import jakarta.transaction.Transactional;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;


@Repository
@Transactional
public class ProduitService implements IDao<produit> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public boolean create(produit produit) {
        Session session = sessionFactory.openSession();
        session.save(produit);
        return true;
    }

    @Override
    public boolean update(produit produit) {
        sessionFactory.getCurrentSession().update(produit);
        return true;
    }

    @Override
    public boolean delete(produit produit) {
        sessionFactory.getCurrentSession().delete(produit);
        return true;
    }

    @Override
    public produit findById(long id) {
        return sessionFactory.getCurrentSession().get(produit.class, id);
    }

    @Override
    public List<produit> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from produit").list();
    }

    public List<produit> findProduitParCategorie(categorie categorie){
        Session session = sessionFactory.getCurrentSession();
        String hqlQuery = "from produit p where p.categorie = :categorie";
        return session.createQuery(hqlQuery, produit.class).setParameter("categorie", categorie).getResultList();
    }

    public List<produit> findProduitsCommandesEntreDates(Date dateDebut, Date dateFin) {
        Session session = sessionFactory.getCurrentSession();
        String hql = "SELECT DISTINCT l.produit FROM lignecommandeproduit l " +
                "WHERE l.commande.date BETWEEN :dateDebut AND :dateFin";
        return session.createQuery(hql, produit.class)
                .setParameter("dateDebut", dateDebut)
                .setParameter("dateFin", dateFin)
                .list();
    }

    public List<produit> findProduitsParCommande(commande commande) {
        Session session = sessionFactory.getCurrentSession();
        String hql = "SELECT l.produit FROM lignecommandeproduit l WHERE l.commande = :commande";
        return session.createQuery(hql, produit.class)
                .setParameter("commande", commande)
                .list();
    }


    public List<produit> findProduitsPrixSuperieur100() {
        Session session = sessionFactory.getCurrentSession();
        return session.createNamedQuery("Produit.findPrixSuperieurA100", produit.class)
                .list();
    }
}
